package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.context.SymbolTable;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.type.EntityType;
import com.flowaid.core.dsl.model.type.EnumType;
import com.flowaid.core.dsl.model.type.UnresolvedTypeName;

/**
 * 引用链接 Pass（第三阶段）。
 *
 * 3-Pass Pipeline：
 * 1. Discovery Pass - Visitor 遍历 AST，创建节点树
 * 2. Indexing Pass - 遍历节点树，将定义注册到 ModuleContext 符号表
 * 3. Linking Pass（当前）- 遍历节点树，解析 Reference，建立连接
 *
 * 链接类型：
 * | 类型 | 路径形式 | 解析方式 |
 * |------|---------|---------|
 * | ModuleFile 数组引用 | 单段 (identifier) | resolvePath |
 * | extends 引用 | 单段 (identifier) | resolvePath |
 * | EntityType.reference | 单段 (identifier) | resolvePath |
 * | EnumType.reference | 单段 (identifier) | resolvePath |
 * | CallReference | 2-3段 (module.file.method 或 file.method) | 分解解析 |
 * | Delegates | 2段 (service.method) | 分解解析 |
 *
 * 报错机制：
 * - 若 resolvePath 返回 empty，调用 reference.addError()
 * - 继续遍历整棵树，收集所有错误（非中断式）
 */
public class LinkingPass {

    private final ModuleContext context;
    private final TypeResolver typeResolver;

    public LinkingPass(ModuleContext context) {
        this.context = context;
        this.typeResolver = new TypeResolver(context);
    }

    /**
     * 链接节点及其子树的引用
     */
    public void link(Node node) {
        link(node, context.getGlobalSymbols());
    }

    /**
     * 链接节点及其子树，带当前作用域上下文
     */
    public void link(Node node, SymbolTable currentScope) {
        if (node == null) return;

        if (node instanceof EntityFile entity) {
            linkEntity(entity, currentScope);
        } else if (node instanceof ServiceFile service) {
            linkService(service, currentScope);
        } else if (node instanceof UtilFile util) {
            linkUtil(util, currentScope);
        } else if (node instanceof ComponentFile component) {
            linkComponent(component, currentScope);
        } else if (node instanceof ModuleFile module) {
            linkModule(module, currentScope);
        } else if (node instanceof EntityType entityType) {
            linkEntityType(entityType);
        } else if (node instanceof EnumType enumType) {
            linkEnumType(enumType);
        } else if (node instanceof UnresolvedTypeName unresolved) {
            typeResolver.resolve(unresolved);
        } else if (node instanceof CallReference callRef) {
            linkCallReference(callRef, currentScope);
        } else if (node instanceof Delegates delegates) {
            linkDelegates(delegates);
        }

        for (Node child : node.children()) {
            link(child, currentScope);
        }
    }

    /**
     * 统一解析引用方法
     */
    private <T extends Node> void resolveReference(Reference<T> ref, Class<T> expectedType) {
        if (ref == null) return;

        context.resolvePath(ref.pathSegments())
                .filter(expectedType::isInstance)
                .map(expectedType::cast)
                .ifPresent(ref::resolve);

        if (!ref.isResolved()) {
            String errorMsg = String.format("Cannot resolve %s: %s (at %s)",
                    expectedType.getSimpleName(),
                    ref.rawText(),
                    ref.range());
            ref.addError(errorMsg);
        }
    }

    /**
     * 链接实体文件
     */
    private void linkEntity(EntityFile entity, SymbolTable currentScope) {
        entity.extends_().ifPresent(ref -> resolveReference(ref, EntityFile.class));
    }

    /**
     * 链接服务文件
     */
    private void linkService(ServiceFile service, SymbolTable currentScope) {
        service.extends_().ifPresent(ref -> resolveReference(ref, ServiceFile.class));
    }

    /**
     * 链接工具文件
     */
    private void linkUtil(UtilFile util, SymbolTable currentScope) {
        util.extends_().ifPresent(ref -> resolveReference(ref, UtilFile.class));
    }

    /**
     * 链接组件文件
     */
    private void linkComponent(ComponentFile component, SymbolTable currentScope) {
        component.extends_().ifPresent(ref -> resolveReference(ref, ComponentFile.class));
    }

    /**
     * 链接模块文件的所有引用
     */
    private void linkModule(ModuleFile module, SymbolTable currentScope) {
        String moduleName = module.identifier();
        SymbolTable moduleScope = context.getGlobalSymbols().getChildScope(moduleName).orElse(currentScope);

        module.services().forEach(ref -> resolveReference(ref, ServiceFile.class));
        module.controllers().forEach(ref -> resolveReference(ref, ControllerFile.class));
        module.entities().forEach(this::resolveEntityOrEnum);
        module.utils().forEach(ref -> resolveReference(ref, UtilFile.class));
        module.components().forEach(ref -> resolveReference(ref, ComponentFile.class));

        for (Node child : module.children()) {
            link(child, moduleScope);
        }
    }

    private void resolveEntityOrEnum(Reference<EntityFile> ref) {
        if (!ref.isResolved()) {
            context.getEntity(ref.rawText()).ifPresent(ref::resolve);
        }
    }

    /**
     * 链接实体类型引用
     *
     * EntityType 有三种形式：
     * 1. 匿名实体 (inlineFields) - 无需链接
     * 2. 标识符引用 (identifier) - 直接使用标识符查找
     * 3. 引用类型 (reference) - 解析 Reference<EntityFile>
     *
     * TODO: 为内联实体分配临时名称并注册到 ModuleContext（方案A）
     *       这样 Hoist 时可以通过 context.resolvePath() 找到内联实体
     */
    private void linkEntityType(EntityType entityType) {
        if (entityType.isInline() || entityType.isAnonymous()) {
            return;
        }

        if (entityType.isReference()) {
            entityType.reference().ifPresent(ref -> resolveReference(ref, EntityFile.class));
        }
    }

    /**
     * 链接枚举类型引用
     *
     * EnumType 有三种形式：
     * 1. 匿名枚举 (inlineValues) - 无需链接
     * 2. 标识符引用 (identifier) - 直接使用标识符查找
     * 3. 引用类型 (reference) - 解析 Reference<EnumFile>
     */
    private void linkEnumType(EnumType enumType) {
        if (enumType.isInline() || enumType.isAnonymous()) {
            return;
        }

        if (enumType.isReference()) {
            enumType.reference().ifPresent(ref -> resolveReference(ref, EnumFile.class));
        }
    }

    /**
     * 链接调用引用
     *
     * CallReference 支持两种路径形式：
     * 1. 两段式: file.method (同一模块内的服务方法) - 在 currentScope 中解析
     * 2. 三段式: module.file.method (跨模块的服务方法) - 先解析 module，再在其作用域中解析 service
     *
     * 解析策略：
     * - 三段式：先解析 module，再在 module 的子作用域中解析 service
     * - 两段式：在 currentScope（当前模块作用域）中解析 service
     */
    private void linkCallReference(CallReference callRef, SymbolTable currentScope) {
        Reference<ModuleFile> moduleRef = callRef.module();
        Reference<ServiceFile> fileRef = callRef.file();

        if (moduleRef != null) { // 三段式
            resolveReference(moduleRef, ModuleFile.class);
            if (moduleRef.isResolved()) {
                String moduleName = moduleRef.target().identifier();
                context.getGlobalSymbols().getChildScope(moduleName)
                        .ifPresent(moduleScope -> resolveInScope(fileRef, ServiceFile.class, moduleScope));
            }
        } else if (fileRef != null) { // 两段式
            resolveInScope(fileRef, ServiceFile.class, currentScope);
            if (fileRef.isResolved() && callRef.module() == null) {
                String moduleName = currentScope.getScopeName().orElse(null);
                if (moduleName != null) {
                    context.getModule(moduleName).ifPresent(moduleFile -> {
                        Reference<ModuleFile> newModuleRef = Reference.single(moduleName, moduleFile.filePath(), moduleFile.range());
                        newModuleRef.resolve(moduleFile);
                        callRef.setModule(newModuleRef); // 提升成三段式
                    });
                }
            }
        }

        if (callRef.module() == null && callRef.file() == null) {
            callRef.addError("CallReference has no valid file reference");
        }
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
    }

    /**
     * 链接委托引用
     *
     * Delegates 是两段式路径：service.method
     * 表示 Controller 将请求委托给 Service 的某个方法
     *
     * 当前实现：解析 service 引用，method 为字符串待后续处理
     */
    private void linkDelegates(Delegates delegates) {
        if (delegates.service() != null) {
            resolveReference(delegates.service(), ServiceFile.class);
        }

        if (delegates.service() == null) {
            delegates.addError("Delegates has no valid service reference");
        }
    }

    public ModuleContext getContext() {
        return context;
    }
}