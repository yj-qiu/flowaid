package com.flowaid.core.dsl.indexing;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.definition.*;

/**
 * 索引构建 Pass（第二阶段）。
 * <p>
 * 3-Pass Pipeline：
 * <ol>
 *   <li>Discovering Pass - Visitor 遍历 AST，创建节点树</li>
 *   <li>Indexing Pass（当前）- 遍历节点树，将定义注册到 ModuleContext 符号表</li>
 *   <li>Linking Pass - 遍历节点树，解析 Reference，建立连接</li>
 * </ol>
 * <p>
 * 职责：
 * <ul>
 *   <li>遍历整个节点树</li>
 *   <li>识别文件级定义（Module, Service, Controller, Entity, Enum, Util, Component）</li>
 *   <li>将定义注册到 ModuleContext 的对应映射中</li>
 *   <li>将 module 内部的定义注册到 module 子作用域</li>
 * </ul>
 * <p>
 * 设计原则：
 * <ul>
 *   <li>非中断式：即使某个节点处理失败，也继续遍历整棵树</li>
 *   <li>树遍历：通过 Node.children() 递归遍历</li>
 * </ul>
 */
public class DefaultIndexingPass implements IndexingPass {

    private final ModuleContext context;

    public DefaultIndexingPass(ModuleContext context) {
        this.context = context;
    }

    /**
     * 索引节点
     *
     * @param node       节点
     * @param moduleName 模块名称
     */
    public void index(Node node, String moduleName) {
        if (node == null) return;

        context.ensureModuleScope(moduleName);

        if (node instanceof ModuleFile module) {
            indexModule(module, moduleName);
        } else if (node instanceof ServiceFile service) {
            indexService(service, moduleName);
        } else if (node instanceof ControllerFile controller) {
            indexController(controller, moduleName);
        } else if (node instanceof EntityFile entity) {
            indexEntity(entity, moduleName);
        } else if (node instanceof EnumFile enumFile) {
            indexEnum(enumFile, moduleName);
        } else if (node instanceof UtilFile util) {
            indexUtil(util, moduleName);
        } else if (node instanceof ComponentFile component) {
            indexComponent(component, moduleName);
        }
    }

    private void indexModule(ModuleFile module, String moduleName) {
        context.addModule(module);

//        for (Node child : module.children()) {
//            index(child, moduleName);
//        }
    }

    private void indexService(ServiceFile service, String moduleName) {
        context.addService(service, moduleName);

        String scopeKey = service.identifier();
        context.getGlobalSymbols().getChildScope(moduleName)
                .flatMap(moduleScope -> moduleScope.getChildScope(scopeKey))
                .ifPresent(serviceScope -> {
                    for (var method : service.methods()) {
                        serviceScope.define(method.identifier(), method);
                    }
                });
    }

    private void indexController(ControllerFile controller, String moduleName) {
        context.addController(controller, moduleName);

        String scopeKey = controller.identifier();
        context.getGlobalSymbols().getChildScope(moduleName)
                .flatMap(moduleScope -> moduleScope.getChildScope(scopeKey))
                .ifPresent(controllerScope -> {
                    for (var endpoint : controller.endpoints()) {
                        controllerScope.define(endpoint.identifier(), endpoint);
                    }
                });
    }

    private void indexEntity(EntityFile entity, String moduleName) {
        context.addEntity(entity, moduleName);

        String scopeKey = entity.identifier();
        context.getGlobalSymbols().getChildScope(moduleName)
                .flatMap(moduleScope -> moduleScope.getChildScope(scopeKey))
                .ifPresent(entityScope -> {
                    for (var field : entity.entityBody()) {
                        entityScope.define(field.identifier(), field);
                    }
                });
    }

    private void indexEnum(EnumFile enumFile, String moduleName) {
        context.addEnum(enumFile, moduleName);
    }

    private void indexUtil(UtilFile util, String moduleName) {
        context.addUtil(util, moduleName);

        String scopeKey = util.identifier();
        context.getGlobalSymbols().getChildScope(moduleName)
                .flatMap(moduleScope -> moduleScope.getChildScope(scopeKey))
                .ifPresent(utilScope -> {
                    for (var method : util.methods()) {
                        utilScope.define(method.identifier(), method);
                    }
                });
    }

    private void indexComponent(ComponentFile component, String moduleName) {
        context.addComponent(component, moduleName);

        String scopeKey = component.identifier();
        context.getGlobalSymbols().getChildScope(moduleName)
                .flatMap(moduleScope -> moduleScope.getChildScope(scopeKey))
                .ifPresent(componentScope -> {
                    for (var method : component.methods()) {
                        componentScope.define(method.identifier(), method);
                    }
                });
    }
}