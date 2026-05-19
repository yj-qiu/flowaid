package com.flowaid.core.dsl.linking;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.Literal;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.context.SymbolTable;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.type.EntityType;
import com.flowaid.core.dsl.model.type.EnumType;
import com.flowaid.core.dsl.model.type.DefinedType;

import java.util.Map;
import java.util.function.BiFunction;

/**
 * 引用链接 Pass（第三阶段）。
 *
 * <h2>3-Pass Pipeline</h2>
 * <ol>
 *   <li>Discovering Pass - Visitor 遍历 AST，创建节点树</li>
 *   <li>Indexing Pass - 遍历节点树，将定义注册到 ModuleContext 符号表</li>
 *   <li>Linking Pass（当前）- 遍历节点树，解析 Reference，建立连接</li>
 * </ol>
 *
 * <h2>链接类型</h2>
 * <table border="1">
 *   <tr><th>类型</th><th>路径形式</th><th>解析方式</th></tr>
 *   <tr><td>ModuleFile 数组引用</td><td>单段 (identifier)</td><td>resolvePath</td></tr>
 *   <tr><td>extends 引用</td><td>单段 (identifier)</td><td>resolvePath</td></tr>
 *   <tr><td>EntityType.reference</td><td>单段 (identifier)</td><td>resolvePath</td></tr>
 *   <tr><td>EnumType.reference</td><td>单段 (identifier)</td><td>resolvePath</td></tr>
 *   <tr><td>CallReference</td><td>2-3段 (module.file.method 或 file.method)</td><td>分解解析</td></tr>
 *   <tr><td>Delegates</td><td>2段 (service.method)</td><td>分解解析</td></tr>
 * </table>
 *
 * <h2>报错机制</h2>
 * <ul>
 *   <li>若 resolvePath 返回 empty，调用 reference.addError()</li>
 *   <li>继续遍历整棵树，收集所有错误（非中断式）</li>
 * </ul>
 *
 * <h2>作用域变换规则</h2>
 * <ul>
 *   <li>进入 ModuleFile：返回 moduleScope</li>
 *   <li>进入 ServiceFile/UtilFile/ComponentFile：返回对应的 fileScope</li>
 *   <li>其他节点类型：返回原 currentScope</li>
 * </ul>
 */
public class DefaultLinkingPass implements LinkingPass {

    /**
     * 节点类型 → 处理函数的映射表。
     *
     * <h2>分派机制</h2>
     * <ul>
     *   <li>容器类型（EntityFile/ServiceFile 等）：进入 child scope，handler 返回新的 scope</li>
     *   <li>叶子类型（EntityType/CallReference 等）：不进入子节点，handler 返回原 scope</li>
     * </ul>
     *
     * <h2>返回值语义</h2>
     * <ul>
     *   <li>返回新 scope：进入下一层，递归时使用新 scope</li>
     *   <li>返回原 scope：保持在当前层，递归时使用原 scope</li>
     * </ul>
     */
    private final Map<Class<?>, BiFunction<Node, SymbolTable, SymbolTable>> HANDLERS = Map.ofEntries(
            Map.entry(EntityFile.class, (node, scope) -> linkEntityFile((EntityFile) node, scope)),
            Map.entry(ServiceFile.class, (node, scope) -> linkServiceFile((ServiceFile) node, scope)),
            Map.entry(ControllerFile.class, (node, scope) -> linkControllerFile((ControllerFile) node, scope)),
            Map.entry(UtilFile.class, (node, scope) -> linkUtilFile((UtilFile) node, scope)),
            Map.entry(ComponentFile.class, (node, scope) -> linkComponentFile((ComponentFile) node, scope)),
            Map.entry(ModuleFile.class, (node, scope) -> linkModule((ModuleFile) node, scope)),
            Map.entry(EntityType.class, (node, scope) -> {
                linkEntityType((EntityType) node, scope);
                return scope;
            }),
            Map.entry(EnumType.class, (node, scope) -> {
                linkEnumType((EnumType) node, scope);
                return scope;
            }),
            Map.entry(DefinedType.class, (node, scope) -> {
                linkDefinedType((DefinedType) node, scope);
                return scope;
            }),
            Map.entry(CallReference.class, (node, scope) -> {
                linkCallReference((CallReference) node, scope);
                return scope;
            }),
            Map.entry(Delegates.class, (node, scope) -> {
                linkDelegates((Delegates) node, scope);
                return scope;
            }),
            Map.entry(Literal.class, (node, scope) -> {
                linkLiteral((Literal) node, scope);
                return scope;
            })
    );

    private final ModuleContext context;

    public DefaultLinkingPass(ModuleContext context) {
        this.context = context;
    }

    /**
     * 链接节点及其子树的引用
     */
    @Override
    public void link(Node node, FileMeta fileMeta) {
        if (node == null) return;

        String moduleName = fileMeta.moduleName();
        SymbolTable moduleScope = context.getGlobalSymbols()
                .getChildScope(moduleName)
                .orElse(context.getGlobalSymbols());
        link(node, moduleScope);
    }

    /**
     * 链接节点及其子树，带当前作用域上下文
     */
    @Override
    public void link(Node node, SymbolTable currentScope) {
        if (node == null) return;

        Class<?> nodeType = node.getClass();
        BiFunction<Node, SymbolTable, SymbolTable> handler = HANDLERS.get(nodeType);

        if (handler != null) {
            currentScope = handler.apply(node, currentScope);
        }

        for (Node child : node.children()) {
            link(child, currentScope);
        }
    }

    /**
     * 链接实体文件，解析 extends 引用后进入 child scope
     */
    private SymbolTable linkEntityFile(EntityFile entity, SymbolTable currentScope) {
        entity.extends_().ifPresent(ref -> resolveInScope(ref, EntityFile.class, currentScope));
        return currentScope.getChildScope(entity.identifier()).orElse(null);
    }

    /**
     * 链接服务文件，解析 extends 引用后进入 child scope
     */
    private SymbolTable linkServiceFile(ServiceFile service, SymbolTable currentScope) {
        service.extends_().ifPresent(ref -> resolveInScope(ref, ServiceFile.class, currentScope));
        return currentScope.getChildScope(service.identifier()).orElse(null);
    }

    /**
     * 链接控制器文件，进入 child scope
     */
    private SymbolTable linkControllerFile(ControllerFile controller, SymbolTable currentScope) {
        return currentScope.getChildScope(controller.identifier()).orElse(null);
    }

    /**
     * 链接工具文件，解析 extends 引用后进入 child scope
     */
    private SymbolTable linkUtilFile(UtilFile util, SymbolTable currentScope) {
        util.extends_().ifPresent(ref -> resolveInScope(ref, UtilFile.class, currentScope));
        return currentScope.getChildScope(util.identifier()).orElse(null);
    }

    /**
     * 链接组件文件，解析 extends 引用后进入 child scope
     */
    private SymbolTable linkComponentFile(ComponentFile component, SymbolTable currentScope) {
        component.extends_().ifPresent(ref -> resolveInScope(ref, ComponentFile.class, currentScope));
        return currentScope.getChildScope(component.identifier()).orElse(null);
    }

    /**
     * 链接模块文件的所有引用
     */
    private SymbolTable linkModule(ModuleFile module, SymbolTable currentScope) {
        String moduleName = module.identifier();
        SymbolTable moduleScope = context.getGlobalSymbols().getChildScope(moduleName).orElse(currentScope);

        module.services().forEach(ref -> resolveInScope(ref, ServiceFile.class, moduleScope));
        module.controllers().forEach(ref -> resolveInScope(ref, ControllerFile.class, moduleScope));
        module.entities().forEach(ref -> resolveEntityOrEnum(ref, moduleName));
        module.utils().forEach(ref -> resolveInScope(ref, UtilFile.class, moduleScope));
        module.components().forEach(ref -> resolveInScope(ref, ComponentFile.class, moduleScope));

        return moduleScope;
    }

    private void resolveEntityOrEnum(Reference<FlowaidFile> ref, String moduleName) {
        if (!ref.isResolved()) {
            context.getEntity(ref.rawText(), moduleName).ifPresent(ref::resolve);
            context.getEnum(ref.rawText(), moduleName).ifPresent(ref::resolve);
        }
    }

    /**
     * 链接实体类型引用
     * TODO: 匿名内联提升时需要保留使用上下文（字段名），以便后续生成语义化的类型名
     *       当前实现只保留了 hash，无法区分语义不同但结构相同的内联类型
     *       考虑方案：
     *       1. 在 EntityFile 中添加 promotedFrom 字段记录提升来源的字段名
     *       2. 或在 Engine 层根据使用上下文重新生成语义化名称
     */
    private void linkEntityType(EntityType entityType, SymbolTable currentScope) {
        SymbolTable moduleScope = currentScope.getParent();
        if (entityType.isInline()) {
            // 内联实体自动提升
            // 1. 计算提升后的标识符
            String moduleName = moduleScope.getScopeName()
                    .orElseThrow(() -> new IllegalStateException("Module scope must have a name"));
            String identifier = entityType.promotedIdentifier(moduleName);

            Range range = entityType.range();
            FileMeta fileMeta = entityType.fileMeta();

            // 2. 查找是否已存在，存在则复用，不存在则创建并注册
            EntityFile entityFile = context.getEntity(identifier, moduleName)
                    .orElseGet(() -> {
                        EntityFile newFile = new EntityFile(identifier, null, entityType.inlineFields(), range, fileMeta);
                        context.addEntity(newFile, moduleName);
                        return newFile;
                    });

            // 3. 更新实体引用，指向虚拟实体文件
            Reference<EntityFile> ref = Reference.single(identifier, fileMeta, range, EntityFile.class);
            ref.resolve(entityFile);
            entityType.setReference(ref);
        } else {
            entityType.reference().ifPresent(ref ->
                    resolveInScope(ref, EntityFile.class, moduleScope));
        }
    }

    /**
     * 链接枚举类型引用
     * TODO: 匿名内联提升时需要保留使用上下文（字段名），以便后续生成语义化的类型名
     *       参见 linkEntityType 的 TODO
     */
    private void linkEnumType(EnumType enumType, SymbolTable currentScope) {
        SymbolTable moduleScope = currentScope.getParent();
        if (enumType.isInline()) {
            // 内联枚举自动提升
            // 1. 计算提升后的标识符
            String moduleName = moduleScope.getScopeName()
                    .orElseThrow(() -> new IllegalStateException("Module scope must have a name"));
            String identifier = enumType.promotedIdentifier(moduleName);

            Range range = enumType.range();
            FileMeta fileMeta = enumType.fileMeta();

            // 2. 查找是否已存在，存在则复用，不存在则创建并注册
            EnumFile enumFile = context.getEnum(identifier, moduleName)
                    .orElseGet(() -> {
                        EnumFile newFile = new EnumFile(identifier, enumType.inlineValues(), range, fileMeta);
                        context.addEnum(newFile, moduleName);
                        return newFile;
                    });

            // 3. 更新枚举引用，指向虚拟枚举文件
            Reference<EnumFile> ref = Reference.single(identifier, fileMeta, range, EnumFile.class);
            ref.resolve(enumFile);
            enumType.setReference(ref);
        } else {
            enumType.reference().ifPresent(ref ->
                    resolveInScope(ref, EnumFile.class, moduleScope));
        }
    }

    /**
     * 链接定义的类型引用（Entity 或 Enum）
     */
    private void linkDefinedType(DefinedType definedType, SymbolTable currentScope) {
        SymbolTable moduleScope = currentScope.getParent();
        String identifier = definedType.identifier();

        moduleScope.resolve(identifier).ifPresent(node -> {
            if (node instanceof EntityFile entityFile) {
                definedType.reference().resolve(entityFile);
            } else if (node instanceof EnumFile enumFile) {
                definedType.reference().resolve(enumFile);
            }
        });

        if (!definedType.reference().isResolved()) {
            definedType.addError("Could not resolve type '" + identifier + "'");
        }
    }

    /**
     * 链接调用引用
     */
    private void linkCallReference(CallReference callRef, SymbolTable currentScope) {
        Reference<ModuleFile> moduleRef = callRef.module();
        Reference<FlowaidFile> fileRef = callRef.file();
        Reference<MethodDeclaration> methodRef = callRef.method();

        if (moduleRef != null) {
            // 3段引用：module.file.method
            resolveReference(moduleRef, ModuleFile.class);
            if (moduleRef.isResolved()) {
                String moduleName = moduleRef.target().identifier();
                SymbolTable moduleScope = context.getGlobalSymbols().getChildScope(moduleName).orElse(currentScope);
                resolveInScope(fileRef, FlowaidFile.class, moduleScope); // 解析文件
                resolveInChildScope(fileRef, methodRef, moduleScope); // 解析方法
            }
        } else if (fileRef != null) {
            SymbolTable moduleScope = currentScope.getParent() != null ? currentScope.getParent() : currentScope;
            resolveInScope(fileRef, FlowaidFile.class, moduleScope);
            resolveInChildScope(fileRef, methodRef, moduleScope);
            String currentModuleName = moduleScope.getScopeName().orElse(null);
            if (currentModuleName != null) {
                ModuleFile currentModule = context.getModule(currentModuleName).orElse(null);
                if (currentModule != null) {
                    Reference<ModuleFile> promotedModuleRef = Reference.single(
                            currentModuleName,
                            callRef.fileMeta(),
                            callRef.range(),
                            ModuleFile.class
                    );
                    promotedModuleRef.resolve(currentModule);
                    callRef.setModule(promotedModuleRef);
                }
            }
        }

    }

    /**
     * 链接委托引用
     */
    private void linkDelegates(Delegates delegates, SymbolTable currentScope) {
        SymbolTable moduleScope = currentScope.getParent();
        Reference<ServiceFile> serviceRef = delegates.service();
        Reference<MethodDeclaration> methodRef = delegates.method();
        if (serviceRef != null) {
            // service.method 两段引用
            resolveInScope(serviceRef, ServiceFile.class, moduleScope);
            resolveInChildScope(serviceRef, methodRef, moduleScope);
        } else {
            delegates.addError("Delegates has no valid service reference");
        }

    }

    /**
     * 链接默认值
     */
    private void linkLiteral(Literal literal, SymbolTable currentScope) {
        if (literal.enumFile() != null) {
            resolveInScope(literal.enumFile(), EnumFile.class, currentScope.getParent());
        }
    }

    /**
     * 在 child scope 中解析 method 引用。
     * 用于 CallReference 和 Delegates 的 method 解析
     */
    private void resolveInChildScope(Reference<? extends FlowaidFile> parentRef,
                                     Reference<MethodDeclaration> methodRef,
                                     SymbolTable parentScope) {
        if (parentRef == null || !parentRef.isResolved()) {
            return;
        }

        String childScopeName = parentRef.target().identifier();
        var childScopeOpt = parentScope.getChildScope(childScopeName);
        if (childScopeOpt.isEmpty()) {
            parentRef.addError("Cannot find scope for: " + childScopeName);
            return;
        }
        childScopeOpt.ifPresent(serviceScope ->
                resolveInScope(methodRef, MethodDeclaration.class, serviceScope));
    }

    /**
     * 在指定作用域中解析引用
     */
    private <T extends Node> void resolveInScope(Reference<T> ref, Class<T> expectedType, SymbolTable scope) {
        if (ref == null || ref.isResolved()) return;

        scope.resolve(ref.rawText())
                .filter(expectedType::isInstance)
                .map(expectedType::cast)
                .ifPresent(ref::resolve);

        if (!ref.isResolved()) {
            String errorMsg = String.format("Could not resolve %s '%s' in scope '%s'",
                    expectedType.getSimpleName(),
                    ref.rawText(),
                    scope.getScopeName().orElse("unknown"));
            ref.addError(errorMsg);
        }
    }

    /**
     * 在全局作用域中解析引用
     */
    private <T extends Node> void resolveReference(Reference<T> ref, Class<T> expectedType) {
        if (ref == null) return;

        context.resolvePath(ref.pathSegments())
                .filter(expectedType::isInstance)
                .map(expectedType::cast)
                .ifPresent(ref::resolve);

        if (!ref.isResolved()) {
            String errorMsg = String.format("Could not resolve %s: %s",
                    expectedType.getSimpleName(),
                    ref.rawText());
            ref.addError(errorMsg);
        }
    }
}
