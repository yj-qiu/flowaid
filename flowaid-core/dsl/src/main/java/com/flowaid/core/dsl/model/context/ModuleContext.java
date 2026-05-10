package com.flowaid.core.dsl.model.context;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.definition.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 模块上下文，整个工程的"上帝对象"。
 * </br>
 * 索引表（哈希索引）：</br>
 * 使用 moduleName.identifier 格式的组合键，实现 O(1) 快速查找</br>
 * 示例："order.OrderService", "product.User"
 * </br>
 * 设计原则：
 * <ol>
 *  <li>哈希索引：用于同模块内快速查找（如 Controller 引用同模块的 Service）</li>
 *  <li>SymbolTable：用于跨模块引用和多段路径解析</li>
 * </ol>
 * 使用流程：
 * <ol>
 *  <li>Indexing Pass：
 *   <ul>
 *    <li>在 globalSymbols 中创建子作用域（ModuleScope）</li>
 *    <li>在 ModuleScope 中注册模块内的定义</li>
 *    <li>将所有文件注册到哈希索引（如 services, entities）</li>
 *   </ul>
 *  </li>
 *  <li>Linking Pass：
 *   <ul>
 *    <li>优先使用哈希索引进行同模块查找</li>
 *    <li>使用 SymbolTable.resolvePath() 进行跨模块引用</li>
 *   </ul>
 *  </li>
 * </ol>
 */
public class ModuleContext {

    /**
     * 模块索引表：moduleName 格式的哈希索引
     * Key 示例："order"
     */
    private final Map<String, ModuleFile> modules = new HashMap<>();

    /**
     * 服务索引表：moduleName.serviceName 格式的哈希索引
     * Key 示例："order.OrderService"
     */
    private final Map<String, ServiceFile> services = new HashMap<>();

    /**
     * 控制器索引表：moduleName.controllerName 格式的哈希索引
     * Key 示例："order.OrderController"
     */
    private final Map<String, ControllerFile> controllers = new HashMap<>();

    /**
     * 实体索引表：moduleName.entityName 格式的哈希索引
     * Key 示例："order.Order"
     */
    private final Map<String, EntityFile> entities = new HashMap<>();

    /**
     * 枚举索引表：moduleName.enumName 格式的哈希索引
     * Key 示例："order.OrderStatus"
     */
    private final Map<String, EnumFile> enums = new HashMap<>();

    /**
     * 工具索引表：moduleName.utilName 格式的哈希索引
     * Key 示例："order.DateUtils"
     */
    private final Map<String, UtilFile> utils = new HashMap<>();

    /**
     * 组件索引表：moduleName.componentName 格式的哈希索引
     * Key 示例："order.CouponCalculator"
     */
    private final Map<String, ComponentFile> components = new HashMap<>();

    /**
     * 全局符号表，内部是树形的作用域
     */
    private final SymbolTable globalSymbols = SymbolTable.newRoot();

    /**
     * 所有文件元信息（用于 UndeclaredFileValidator）
     */
    private List<FileMeta> allFiles = List.of();

    /**
     * 所有诊断信息（WARNING 和 ERROR）
     */
    private final List<Diagnostic> diagnostics = new ArrayList<>();

    /**
     * 获取全局符号表
     */
    public SymbolTable getGlobalSymbols() {
        return globalSymbols;
    }

    /**
     * 添加诊断信息
     */
    public void addDiagnostic(Diagnostic diagnostic) {
        diagnostics.add(diagnostic);
    }

    /**
     * 添加诊断信息集合
     */
    public void addDiagnostics(List<Diagnostic> diagnostics) {
        this.diagnostics.addAll(diagnostics);
    }

    /**
     * 获取所有诊断信息
     */
    public List<Diagnostic> getDiagnostics() {
        return List.copyOf(diagnostics);
    }

    /**
     * 设置所有文件元信息
     */
    public void setAllFiles(List<FileMeta> allFiles) {
        this.allFiles = allFiles != null ? List.copyOf(allFiles) : List.of();
    }

    /**
     * 获取所有文件元信息
     */
    public List<FileMeta> getAllFiles() {
        return allFiles;
    }

    /**
     * 注册模块文件
     */
    public void addModule(ModuleFile module) {
        String moduleName = module.identifier();
        modules.put(moduleName, module);
        globalSymbols.define(moduleName, module);
    }

    /**
     * 确保模块作用域已建立
     */
    public void ensureModuleScope(String moduleName) {
        if (globalSymbols.getChildScope(moduleName).isEmpty()) {
            globalSymbols.createChildScope(moduleName);
        }
    }

    /**
     * 注册服务文件，并在模块作用域下创建服务作用域
     *
     * @param service    服务文件
     * @param moduleName 服务所属的模块名称
     */
    public void addService(ServiceFile service, String moduleName) {
        String key = moduleName + "." + service.identifier();
        services.put(key, service);

        globalSymbols.getChildScope(moduleName).ifPresent(moduleScope -> {
            moduleScope.define(service.identifier(), service);
            moduleScope.createChildScope(service.identifier());
        });
    }

    /**
     * 注册控制器文件，并在模块作用域下创建控制器作用域
     *
     * @param controller 控制器文件
     * @param moduleName 控制器所属的模块名称
     */
    public void addController(ControllerFile controller, String moduleName) {
        String key = moduleName + "." + controller.identifier();
        controllers.put(key, controller);

        globalSymbols.getChildScope(moduleName).ifPresent(moduleScope -> {
            moduleScope.define(controller.identifier(), controller);
            moduleScope.createChildScope(controller.identifier());
        });
    }

    /**
     * 注册实体文件，并在模块作用域下创建实体作用域
     *
     * @param entity     实体文件
     * @param moduleName 实体所属的模块名称
     */
    public void addEntity(EntityFile entity, String moduleName) {
        String key = moduleName + "." + entity.identifier();
        entities.put(key, entity);

        globalSymbols.getChildScope(moduleName).ifPresent(moduleScope -> {
            moduleScope.define(entity.identifier(), entity);
            moduleScope.createChildScope(entity.identifier());
        });
    }

    /**
     * 注册枚举文件，并在模块作用域下创建枚举作用域
     *
     * @param enumFile   枚举文件
     * @param moduleName 枚举所属的模块名称
     */
    public void addEnum(EnumFile enumFile, String moduleName) {
        String key = moduleName + "." + enumFile.identifier();
        enums.put(key, enumFile);

        globalSymbols.getChildScope(moduleName).ifPresent(moduleScope -> {
            moduleScope.define(enumFile.identifier(), enumFile);
            moduleScope.createChildScope(enumFile.identifier());
        });
    }

    /**
     * 注册工具文件，并在模块作用域下创建工具作用域
     *
     * @param util       工具文件
     * @param moduleName 工具所属的模块名称
     */
    public void addUtil(UtilFile util, String moduleName) {
        String key = moduleName + "." + util.identifier();
        utils.put(key, util);

        globalSymbols.getChildScope(moduleName).ifPresent(moduleScope -> {
            moduleScope.define(util.identifier(), util);
            moduleScope.createChildScope(util.identifier());
        });
    }

    /**
     * 注册组件文件，并在模块作用域下创建组件作用域
     *
     * @param component  组件文件
     * @param moduleName 组件所属的模块名称
     */
    public void addComponent(ComponentFile component, String moduleName) {
        String key = moduleName + "." + component.identifier();
        components.put(key, component);

        globalSymbols.getChildScope(moduleName).ifPresent(moduleScope -> {
            moduleScope.define(component.identifier(), component);
            moduleScope.createChildScope(component.identifier());
        });
    }

    /**
     * 查询模块
     */
    public Optional<ModuleFile> getModule(String name) {
        ModuleFile result = modules.get(name);
        if (result != null) {
            return Optional.of(result);
        }
        Node node = globalSymbols.resolve(name).orElse(null);
        if (node instanceof ModuleFile m) {
            return Optional.of(m);
        }
        return Optional.empty();
    }

    /**
     * 查询服务：优先查哈希索引，索引找不到则查符号表
     *
     * @param name       服务名称
     * @param moduleName 服务所属的模块名称
     */
    public Optional<ServiceFile> getService(String name, String moduleName) {
        // 1. 优先尝试快速索引
        String key = moduleName + "." + name;
        ServiceFile indexed = services.get(key);
        if (indexed != null) {
            return Optional.of(indexed);
        }

        // 2. 索引未命中，走符号表路径消解
        List<String> path = List.of(moduleName, name);
        return globalSymbols.resolvePath(path)
                .filter(node -> node instanceof ServiceFile)
                .map(node -> (ServiceFile) node);
    }

    /**
     * 查询控制器：优先查哈希索引，索引找不到则查符号表
     *
     * @param name       控制器名称
     * @param moduleName 控制器所属的模块名称
     */
    public Optional<ControllerFile> getController(String name, String moduleName) {
        // 1. 优先尝试快速索引
        String key = moduleName + "." + name;
        ControllerFile indexed = controllers.get(key);
        if (indexed != null) {
            return Optional.of(indexed);
        }

        // 2. 索引未命中，走符号表路径消解
        List<String> path = List.of(moduleName, name);
        return globalSymbols.resolvePath(path)
                .filter(node -> node instanceof ControllerFile)
                .map(node -> (ControllerFile) node);
    }

    /**
     * 查询实体：优先查哈希索引，索引找不到则查符号表
     *
     * @param name       实体名称
     * @param moduleName 实体所属的模块名称
     */
    public Optional<EntityFile> getEntity(String name, String moduleName) {
        // 1. 优先尝试快速索引
        String key = moduleName + "." + name;
        EntityFile indexed = entities.get(key);
        if (indexed != null) {
            return Optional.of(indexed);
        }

        // 2. 索引未命中，走符号表路径消解
        List<String> path = List.of(moduleName, name);
        return globalSymbols.resolvePath(path)
                .filter(node -> node instanceof EntityFile)
                .map(node -> (EntityFile) node);
    }

    /**
     * 查询枚举：优先查哈希索引，索引找不到则查符号表
     *
     * @param name       枚举名称
     * @param moduleName 枚举所属的模块名称
     */
    public Optional<EnumFile> getEnum(String name, String moduleName) {
        // 1. 优先尝试快速索引
        String key = moduleName + "." + name;
        EnumFile indexed = enums.get(key);
        if (indexed != null) {
            return Optional.of(indexed);
        }

        // 2. 索引未命中，走符号表路径消解
        List<String> path = List.of(moduleName, name);
        return globalSymbols.resolvePath(path)
                .filter(node -> node instanceof EnumFile)
                .map(node -> (EnumFile) node);
    }

    /**
     * 查询工具：优先查哈希索引，索引找不到则查符号表
     *
     * @param name       工具名称
     * @param moduleName 工具所属的模块名称
     */
    public Optional<UtilFile> getUtil(String name, String moduleName) {
        // 1. 优先尝试快速索引
        String key = moduleName + "." + name;
        UtilFile indexed = utils.get(key);
        if (indexed != null) {
            return Optional.of(indexed);
        }

        // 2. 索引未命中，走符号表路径消解
        List<String> path = List.of(moduleName, name);
        return globalSymbols.resolvePath(path)
                .filter(node -> node instanceof UtilFile)
                .map(node -> (UtilFile) node);
    }

    /**
     * 查询组件：优先查哈希索引，索引找不到则查符号表
     *
     * @param name       组件名称
     * @param moduleName 组件所属的模块名称
     */
    public Optional<ComponentFile> getComponent(String name, String moduleName) {
        // 1. 优先尝试快速索引
        String key = moduleName + "." + name;
        ComponentFile indexed = components.get(key);
        if (indexed != null) {
            return Optional.of(indexed);
        }

        // 2. 索引未命中，走符号表路径消解
        List<String> path = List.of(moduleName, name);
        return globalSymbols.resolvePath(path)
                .filter(node -> node instanceof ComponentFile)
                .map(node -> (ComponentFile) node);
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

    public SymbolTable getModuleScope(String moduleName) {
        return globalSymbols.getChildScope(moduleName).orElse(null);
    }
}
