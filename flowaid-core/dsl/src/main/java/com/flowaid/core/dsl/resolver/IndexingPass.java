package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.context.SymbolTable;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Reference;

import java.nio.file.Path;

/**
 * 索引构建 Pass（第二阶段）。
 *
 * 3-Pass Pipeline：
 * 1. Discovery Pass - Visitor 遍历 AST，创建节点树
 * 2. Indexing Pass（当前）- 遍历节点树，将定义注册到 ModuleContext 符号表
 * 3. Linking Pass - 遍历节点树，解析 Reference，建立连接
 *
 * 职责：
 * - 遍历整个节点树
 * - 识别文件级定义（Module, Service, Controller, Entity, Enum, Util, Component）
 * - 将定义注册到 ModuleContext 的对应映射中
 * - 将 module 内部的定义注册到 module 子作用域
 *
 * 设计原则：
 * - 非中断式：即使某个节点处理失败，也继续遍历整棵树
 * - 树遍历：通过 Node.children() 递归遍历
 */
public class IndexingPass {

    private final ModuleContext context;

    public IndexingPass(ModuleContext context) {
        this.context = context;
    }

    /**
     * 索引节点及其子树
     */
    public void index(Node node) {
        if (node == null) return;

        if (node instanceof ModuleFile module) {
            indexModule(module);
            return;
        } else if (node instanceof ServiceFile service) {
            indexService(service);
        } else if (node instanceof ControllerFile controller) {
            indexController(controller);
        } else if (node instanceof EntityFile entity) {
            indexEntity(entity);
        } else if (node instanceof EnumFile enumFile) {
            indexEnum(enumFile);
        } else if (node instanceof UtilFile util) {
            indexUtil(util);
        } else if (node instanceof ComponentFile component) {
            indexComponent(component);
        }

        for (Node child : node.children()) {
            index(child);
        }
    }

    private void indexModule(ModuleFile module) {
        context.addModule(module);
        String moduleName = module.identifier();
        SymbolTable moduleScope = context.getGlobalSymbols().getChildScope(moduleName).orElse(null);

        for (Reference<ServiceFile> ref : module.services()) {
            context.getService(ref.rawText()).ifPresent(service -> {
                if (moduleScope != null) {
                    moduleScope.define(service.identifier(), service);
                }
            });
        }
        for (Reference<ControllerFile> ref : module.controllers()) {
            context.getController(ref.rawText()).ifPresent(controller -> {
                if (moduleScope != null) {
                    moduleScope.define(controller.identifier(), controller);
                }
            });
        }
        for (Reference<EntityFile> ref : module.entities()) {
            context.getEntity(ref.rawText()).ifPresent(entity -> {
                if (moduleScope != null) {
                    moduleScope.define(entity.identifier(), entity);
                }
            });
        }
        for (Reference<EnumFile> ref : module.enums()) {
            context.getEnum(ref.rawText()).ifPresent(enumFile -> {
                if (moduleScope != null) {
                    moduleScope.define(enumFile.identifier(), enumFile);
                }
            });
        }
        for (Reference<UtilFile> ref : module.utils()) {
            context.getUtil(ref.rawText()).ifPresent(util -> {
                if (moduleScope != null) {
                    moduleScope.define(util.identifier(), util);
                }
            });
        }
        for (Reference<ComponentFile> ref : module.components()) {
            context.getComponent(ref.rawText()).ifPresent(component -> {
                if (moduleScope != null) {
                    moduleScope.define(component.identifier(), component);
                }
            });
        }

        for (Node child : module.children()) {
            index(child);
        }
    }

    private void indexService(ServiceFile service) {
        context.addService(service);
    }

    private void indexController(ControllerFile controller) {
        context.addController(controller);
    }

    private void indexEntity(EntityFile entity) {
        context.addEntity(entity);
    }

    private void indexEnum(EnumFile enumFile) {
        context.addEnum(enumFile);
    }

    private void indexUtil(UtilFile util) {
        context.addUtil(util);
    }

    private void indexComponent(ComponentFile component) {
        context.addComponent(component);
    }

    public ModuleContext getContext() {
        return context;
    }
}