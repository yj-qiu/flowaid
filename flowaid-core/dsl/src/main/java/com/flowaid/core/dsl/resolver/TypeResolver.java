package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.type.*;

import java.nio.file.Path;
import java.util.Set;

/**
 * 类型解析器 - 负责将 UnresolvedTypeName 转换为具体类型。
 *
 * 核心职责：
 * 1. 内置类型检查：如果是白名单内的类型（如 String, Integer），转换为 PrimitiveType
 * 2. 自定义实体查找：在 SymbolTable 中查找 EntityFile
 * 3. 自定义枚举查找：在 SymbolTable 中查找 EnumFile
 * 4. 未知类型处理：报 Diagnostic 错误，返回 ErrorType
 *
 * 使用场景：
 * 在 LinkingPass 遍历节点时，对 UnresolvedTypeName 调用 resolve() 方法
 */
public class TypeResolver {

    private static final Set<String> PRIMITIVE_TYPE_NAMES = Set.of(
            "String", "Long", "Integer", "Boolean", "Double", "Float",
            "BigDecimal", "LocalDate", "LocalDateTime", "LocalTime", "Date", "Object"
    );

    private final ModuleContext context;

    public TypeResolver(ModuleContext context) {
        this.context = context;
    }

    /**
     * 解析未解析的类型名
     *
     * @param unresolved 未解析的类型名
     * @return 解析后的具体类型
     */
    public Type resolve(UnresolvedTypeName unresolved) {
        String name = unresolved.name();
        Range range = unresolved.range();
        Path filePath = unresolved.filePath();

        if (isPrimitive(name)) {
            return new PrimitiveType(name, range, filePath);
        }

        String lookupName = name.contains(".") ? extractSimpleName(name) : name;

        if (isEnum(lookupName)) {
            Reference<EnumFile> ref = Reference.single(lookupName, filePath, range);
            context.getEnum(lookupName).ifPresent(ref::resolve);
            if (!ref.isResolved()) {
                unresolved.addError("Cannot resolve enum: " + lookupName);
            }
            return new EnumType(ref, range, filePath);
        }

        if (isEntity(lookupName)) {
            Reference<EntityFile> ref = Reference.single(lookupName, filePath, range);
            context.getEntity(lookupName).ifPresent(ref::resolve);
            if (!ref.isResolved()) {
                unresolved.addError("Cannot resolve entity: " + lookupName);
            }
            return new EntityType(ref, range, filePath);
        }

        unresolved.addError("Unknown type: " + name);
        return new PrimitiveType(name, range, filePath);
    }

    private String extractSimpleName(String fullName) {
        if (fullName.contains(".")) {
            String[] segments = fullName.split("\\.");
            return segments[segments.length - 1];
        }
        return fullName;
    }

    /**
     * 判断是否为内置类型
     */
    public boolean isPrimitive(String name) {
        return PRIMITIVE_TYPE_NAMES.contains(name);
    }

    /**
     * 判断是否为枚举
     */
    public boolean isEnum(String name) {
        return context.getEnum(name).isPresent();
    }

    /**
     * 判断是否为实体
     */
    public boolean isEntity(String name) {
        return context.getEntity(name).isPresent();
    }

    /**
     * 尝试解析类型，根据名称自动判断类型
     */
    public Type tryResolve(String name, Range range, Path filePath) {
        UnresolvedTypeName unresolved = new UnresolvedTypeName(name, range, filePath);
        return resolve(unresolved);
    }
}