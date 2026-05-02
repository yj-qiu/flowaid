package com.flowaid.core.dsl.model.context;

import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.core.Node;

import java.util.*;

/**
 * 模块上下文，整个工程的"上帝对象"。
 *
 * 集成 SymbolTable 作为层级命名空间：
 * 1. Global Scope (Root) - 存储所有 ModuleFile
 * 2. Module Scope - 存储模块下的 Service, Entity, Controller, Util, Component
 *
 * 使用流程：
 * 1. Indexing Pass：
 *    - 将所有文件注册到对应类型的映射（如 services, entities）
 *    - 在 globalSymbols 中创建子作用域（ModuleScope）
 *    - 在 ModuleScope 中注册模块内的定义
 *
 * 2. Linking Pass：
 *    - 调用 symbolTable.resolvePath(reference.pathSegments())
 *    - 若返回 empty，调用 reference.addError()
 *
 * 设计原则：
 * - 按类型分开存储，便于精确查找
 * - 同时维护层级符号表，支持多段路径解析
 */
public class ModuleContext {

    private final Map<String, ModuleFile> modules = new HashMap<>();
    private final Map<String, ServiceFile> services = new HashMap<>();
    private final Map<String, ControllerFile> controllers = new HashMap<>();
    private final Map<String, EntityFile> entities = new HashMap<>();
    private final Map<String, EnumFile> enums = new HashMap<>();
    private final Map<String, UtilFile> utils = new HashMap<>();
    private final Map<String, ComponentFile> components = new HashMap<>();

    private final SymbolTable globalSymbols = new SymbolTable("global");

    /**
     * 获取全局符号表
     */
    public SymbolTable getGlobalSymbols() {
        return globalSymbols;
    }

    /**
     * 注册模块文件
     */
    public void addModule(ModuleFile module) {
        modules.put(module.identifier(), module);
        globalSymbols.define(module.identifier(), module);
        globalSymbols.createChildScope(module.identifier());
    }

    /**
     * 注册服务文件
     * @param service 服务文件
     * @param moduleName 服务所属的模块名称（可选，用于跨模块引用）
     */
    public void addService(ServiceFile service, String moduleName) {
        services.put(service.identifier(), service);
        if (moduleName != null) {
            globalSymbols.define(service.identifier(), service);
            SymbolTable moduleScope = globalSymbols.getChildScope(moduleName).orElse(null);
            if (moduleScope != null) {
                moduleScope.define(service.identifier(), service);
            }
        } else {
            globalSymbols.define(service.identifier(), service);
        }
    }

    public void addService(ServiceFile service) {
        addService(service, null);
    }

    /**
     * 注册控制器文件
     */
    public void addController(ControllerFile controller, String moduleName) {
        controllers.put(controller.identifier(), controller);
        if (moduleName != null) {
            globalSymbols.define(controller.identifier(), controller);
            SymbolTable moduleScope = globalSymbols.getChildScope(moduleName).orElse(null);
            if (moduleScope != null) {
                moduleScope.define(controller.identifier(), controller);
            }
        } else {
            globalSymbols.define(controller.identifier(), controller);
        }
    }

    public void addController(ControllerFile controller) {
        addController(controller, null);
    }

    /**
     * 注册实体文件
     */
    public void addEntity(EntityFile entity, String moduleName) {
        entities.put(entity.identifier(), entity);
        if (moduleName != null) {
            globalSymbols.define(entity.identifier(), entity);
            SymbolTable moduleScope = globalSymbols.getChildScope(moduleName).orElse(null);
            if (moduleScope != null) {
                moduleScope.define(entity.identifier(), entity);
            }
        } else {
            globalSymbols.define(entity.identifier(), entity);
        }
    }

    public void addEntity(EntityFile entity) {
        addEntity(entity, null);
    }

    /**
     * 注册枚举文件
     */
    public void addEnum(EnumFile enumFile, String moduleName) {
        enums.put(enumFile.identifier(), enumFile);
        if (moduleName != null) {
            globalSymbols.define(enumFile.identifier(), enumFile);
            SymbolTable moduleScope = globalSymbols.getChildScope(moduleName).orElse(null);
            if (moduleScope != null) {
                moduleScope.define(enumFile.identifier(), enumFile);
            }
        } else {
            globalSymbols.define(enumFile.identifier(), enumFile);
        }
    }

    public void addEnum(EnumFile enumFile) {
        addEnum(enumFile, null);
    }

    /**
     * 注册工具文件
     */
    public void addUtil(UtilFile util, String moduleName) {
        utils.put(util.identifier(), util);
        if (moduleName != null) {
            globalSymbols.define(util.identifier(), util);
            SymbolTable moduleScope = globalSymbols.getChildScope(moduleName).orElse(null);
            if (moduleScope != null) {
                moduleScope.define(util.identifier(), util);
            }
        } else {
            globalSymbols.define(util.identifier(), util);
        }
    }

    public void addUtil(UtilFile util) {
        addUtil(util, null);
    }

    /**
     * 注册组件文件
     */
    public void addComponent(ComponentFile component, String moduleName) {
        components.put(component.identifier(), component);
        if (moduleName != null) {
            globalSymbols.define(component.identifier(), component);
            SymbolTable moduleScope = globalSymbols.getChildScope(moduleName).orElse(null);
            if (moduleScope != null) {
                moduleScope.define(component.identifier(), component);
            }
        } else {
            globalSymbols.define(component.identifier(), component);
        }
    }

    public void addComponent(ComponentFile component) {
        addComponent(component, null);
    }

    /**
     * 查询模块
     */
    public Optional<ModuleFile> getModule(String name) {
        return Optional.ofNullable(modules.get(name));
    }

    /**
     * 查询服务
     */
    public Optional<ServiceFile> getService(String name) {
        return Optional.ofNullable(services.get(name));
    }

    /**
     * 查询控制器
     */
    public Optional<ControllerFile> getController(String name) {
        return Optional.ofNullable(controllers.get(name));
    }

    /**
     * 查询实体
     */
    public Optional<EntityFile> getEntity(String name) {
        return Optional.ofNullable(entities.get(name));
    }

    /**
     * 查询枚举
     */
    public Optional<EnumFile> getEnum(String name) {
        return Optional.ofNullable(enums.get(name));
    }

    /**
     * 查询工具
     */
    public Optional<UtilFile> getUtil(String name) {
        return Optional.ofNullable(utils.get(name));
    }

    /**
     * 查询组件
     */
    public Optional<ComponentFile> getComponent(String name) {
        return Optional.ofNullable(components.get(name));
    }

    /**
     * 全局解析：根据标识符查找节点（向上递归）
     */
    public Optional<Node> resolveGlobal(String name) {
        return globalSymbols.resolve(name);
    }

    /**
     * 全局路径解析：解析多段路径（支持 A.B.C 形式）
     *
     * @param segments 路径段列表
     * @return 目标节点（如果存在）
     */
    public Optional<Node> resolvePath(List<String> segments) {
        return globalSymbols.resolvePath(segments);
    }

    /**
     * 获取所有模块
     */
    public Map<String, ModuleFile> allModules() {
        return Map.copyOf(modules);
    }

    /**
     * 获取所有服务
     */
    public Map<String, ServiceFile> allServices() {
        return Map.copyOf(services);
    }

    /**
     * 获取所有控制器
     */
    public Map<String, ControllerFile> allControllers() {
        return Map.copyOf(controllers);
    }

    /**
     * 获取所有实体
     */
    public Map<String, EntityFile> allEntities() {
        return Map.copyOf(entities);
    }

    /**
     * 获取所有枚举
     */
    public Map<String, EnumFile> allEnums() {
        return Map.copyOf(enums);
    }

    /**
     * 获取所有工具
     */
    public Map<String, UtilFile> allUtils() {
        return Map.copyOf(utils);
    }

    /**
     * 获取所有组件
     */
    public Map<String, ComponentFile> allComponents() {
        return Map.copyOf(components);
    }
}