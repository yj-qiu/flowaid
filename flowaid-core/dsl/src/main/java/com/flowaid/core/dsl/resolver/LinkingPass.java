package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.Literal;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.context.SymbolTable;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.type.EntityType;
import com.flowaid.core.dsl.model.type.EnumType;

/**
 * 引用链接 Pass（第三阶段）。
 *
 * <h2>3-Pass Pipeline</h2>
 * <ol>
 *   <li>Discovery Pass - Visitor 遍历 AST，创建节点树</li>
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
public class LinkingPass {

    private final ModuleContext context;

    public LinkingPass(ModuleContext context) {
        this.context = context;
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

        if (currentScope == null)
            return;

        if (node instanceof EntityFile entity) {
            currentScope = linkEntity(entity, currentScope);
        } else if (node instanceof ServiceFile service) {
            currentScope = linkService(service, currentScope);
        } else if (node instanceof ControllerFile controller) {
            currentScope = linkController(controller, currentScope);
        } else if (node instanceof UtilFile util) {
            currentScope = linkUtil(util, currentScope);
        } else if (node instanceof ComponentFile component) {
            currentScope = linkComponent(component, currentScope);
        } else if (node instanceof ModuleFile module) {
            currentScope = linkModule(module, currentScope);
        } else if (node instanceof EntityType entityType) {
            linkEntityType(entityType, currentScope);
            return;
        } else if (node instanceof EnumType enumType) {
            linkEnumType(enumType, currentScope);
            return;
        } else if (node instanceof CallReference callRef) {
            linkCallReference(callRef, currentScope);
            return;
        } else if (node instanceof Delegates delegates) {
            linkDelegates(delegates, currentScope);
            return;
        } else if (node instanceof Literal literal) {
            linkLiteral(literal, currentScope);
            return;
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
            String errorMsg = String.format("Cannot resolve %s: %s",
                    expectedType.getSimpleName(),
                    ref.rawText());
            ref.addError(errorMsg);
        }
    }

    /**
     * 链接实体文件
     */
    private SymbolTable linkEntity(EntityFile entity, SymbolTable currentScope) {
        return currentScope.getChildScope(entity.identifier()).orElse(null);
    }

    /**
     * 链接服务文件
     */
    private SymbolTable linkService(ServiceFile service, SymbolTable currentScope) {
        return currentScope.getChildScope(service.identifier()).orElse(null);
    }

    /**
     * 链接控制层
     */
    private SymbolTable linkController(ControllerFile controller, SymbolTable currentScope) {
        return currentScope.getChildScope(controller.identifier()).orElse(null);
    }

    /**
     * 链接工具文件
     */
    private SymbolTable linkUtil(UtilFile util, SymbolTable currentScope) {
        return currentScope.getChildScope(util.identifier()).orElse(null);
    }

    /**
     * 链接组件文件
     */
    private SymbolTable linkComponent(ComponentFile component, SymbolTable currentScope) {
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
     */
    private void linkEntityType(EntityType entityType, SymbolTable currentScope) {
        if (entityType.isInline() || entityType.isAnonymous()) {
            return;
        }

        if (entityType.identifier().isPresent()) {
            String name = entityType.identifier().get();
            currentScope.getScopeName().flatMap(moduleName -> context.getEntity(name, moduleName)).ifPresent(entity -> {
                entityType.reference().ifPresent(ref -> ref.resolve(entity));
            });
        }

        if (entityType.isReference()) {
            entityType.reference().ifPresent(ref -> resolveReference(ref, EntityFile.class));
        }

    }

    /**
     * 链接枚举类型引用
     */
    private void linkEnumType(EnumType enumType, SymbolTable currentScope) {
        if (enumType.isInline() || enumType.isAnonymous()) {
            return;
        }

        if (enumType.identifier().isPresent()) {
            String name = enumType.identifier().get();
            currentScope.getScopeName().flatMap(moduleName -> context.getEnum(name, moduleName)).ifPresent(enumFile -> {
                enumType.reference().ifPresent(ref -> ref.resolve(enumFile));
            });
        }

        if (enumType.isReference()) {
            enumType.reference().ifPresent(ref -> resolveReference(ref, EnumFile.class));
        }

    }

    /**
     * 链接调用引用
     */
    private void linkCallReference(CallReference callRef, SymbolTable currentScope) {
        Reference<ModuleFile> moduleRef = callRef.module();
        Reference<ServiceFile> fileRef = callRef.file();
        Reference<MethodDeclaration> methodRef = callRef.method();

        if (moduleRef != null) {
            resolveReference(moduleRef, ModuleFile.class);
            if (moduleRef.isResolved()) {
                String moduleName = moduleRef.target().identifier();
                SymbolTable moduleScope = context.getGlobalSymbols().getChildScope(moduleName).orElse(currentScope);
                resolveInScope(fileRef, ServiceFile.class, moduleScope);
                if (fileRef.isResolved()) {
                    moduleScope.getChildScope(fileRef.target().identifier())
                            .ifPresent(serviceScope -> resolveInScope(methodRef, MethodDeclaration.class, serviceScope));
                }
            }
        } else if (fileRef != null) {
            // 2-segment 引用（如 UserService.checkRefund），从 module scope 查找
            SymbolTable moduleScope = currentScope.getParent() != null ? currentScope.getParent() : currentScope;
            resolveInScope(fileRef, ServiceFile.class, moduleScope);
            if (fileRef.isResolved()) {
                String childScopeName = fileRef.target().identifier();
                var childScopeOpt = moduleScope.getChildScope(childScopeName);
                if (childScopeOpt.isEmpty()) {
                    fileRef.addError("Cannot find scope for file: " + childScopeName);
                }
                childScopeOpt.ifPresent(serviceScope -> {
                    resolveInScope(methodRef, MethodDeclaration.class, serviceScope);
                });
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
            resolveInScope(serviceRef, ServiceFile.class, moduleScope);
            if (serviceRef.isResolved()) {
                String childScopeName = serviceRef.target().identifier();
                var childScopeOpt = moduleScope.getChildScope(childScopeName);
                if (childScopeOpt.isEmpty()) {
                    serviceRef.addError("Cannot find scope for service: " + childScopeName);
                }
                childScopeOpt.ifPresent(serviceScope -> {
                    resolveInScope(methodRef, MethodDeclaration.class, serviceScope);
                });
            }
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
     * 在指定作用域中解析引用
     */
    private <T extends Node> void resolveInScope(Reference<T> ref, Class<T> expectedType, SymbolTable scope) {
        if (ref == null || ref.isResolved()) return;

        scope.resolve(ref.rawText())
                .filter(expectedType::isInstance)
                .map(expectedType::cast)
                .ifPresent(ref::resolve);

        if (!ref.isResolved()) {
            String errorMsg = String.format("Cannot resolve %s '%s' in scope '%s'",
                    expectedType.getSimpleName(),
                    ref.rawText(),
                    scope.getScopeName().orElse("unknown"));
            ref.addError(errorMsg);
        }
    }
}
