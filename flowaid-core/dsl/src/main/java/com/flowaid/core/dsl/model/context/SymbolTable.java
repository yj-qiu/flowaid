package com.flowaid.core.dsl.model.context;

import com.flowaid.core.dsl.model.core.Node;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 符号表，用于存储和解析标识符到节点的映射。
 *
 * 设计：层级命名空间（Hierarchical Namespace）
 * - 支持父作用域指针，实现向上递归查找
 * - 支持多段路径解析（resolvePath），处理 A.B.C 形式
 *
 * 作用域层级：
 * 1. Global Scope (Root) - 存储所有 Module
 * 2. Module Scope - 存储模块下的 Service, Entity, Controller
 * 3. Service/Entity Scope - 存储 Method 或 Field
 *
 * 功能：
 * 1. 定义（define）：将标识符注册到当前作用域
 * 2. 解析（resolve）：向上递归查找标识符
 * 3. 路径解析（resolvePath）：处理多段路径，如 Module.Service.Method
 * 4. 作用域管理：支持创建带父引用的子作用域
 */
public class SymbolTable {

    private final SymbolTable parent;
    private final String scopeName;
    private final Map<String, Node> symbols = new HashMap<>();
    private final Map<String, SymbolTable> children = new HashMap<>();

    /**
     * 创建根作用域
     */
    public SymbolTable() {
        this(null, "root");
    }

    /**
     * 创建带名称的根作用域
     */
    public SymbolTable(String scopeName) {
        this(null, scopeName);
    }

    /**
     * 创建子作用域
     *
     * @param parent 父作用域
     * @param scopeName 作用域名称
     */
    public SymbolTable(SymbolTable parent, String scopeName) {
        this.parent = parent;
        this.scopeName = scopeName;
    }

    /**
     * 定义一个符号
     *
     * @param name 标识符名称
     * @param node 对应的节点
     */
    public void define(String name, Node node) {
        symbols.put(name, node);
    }

    /**
     * 解析符号到节点（向上递归查找）
     *
     * @param name 标识符名称
     * @return 对应的节点（如果存在）
     */
    public Optional<Node> resolve(String name) {
        if (symbols.containsKey(name)) {
            return Optional.ofNullable(symbols.get(name));
        }
        if (parent != null) {
            return parent.resolve(name);
        }
        return Optional.empty();
    }

    /**
     * 解析多段路径（如 ["UserModule", "UserService", "save"]）
     *
     * 工作原理：
     * 1. 第一段在当前作用域（或向上查找）定位节点
     * 2. 如果还有更多段，尝试获取该节点对应的子作用域继续查找
     *
     * @param segments 路径段列表
     * @return 目标节点（如果存在）
     */
    public Optional<Node> resolvePath(List<String> segments) {
        if (segments == null || segments.isEmpty()) {
            return Optional.empty();
        }

        String first = segments.get(0);

        if (segments.size() == 1) {
            return resolve(first);
        }

        Optional<Node> nodeOpt = resolve(first);
        if (nodeOpt.isEmpty()) {
            return Optional.empty();
        }

        String nodeName = nodeOpt.get().getClass().getSimpleName();
        SymbolTable childScope = children.get(nodeName + ":" + first);

        if (childScope != null) {
            return childScope.resolvePath(segments.subList(1, segments.size()));
        }

        return Optional.empty();
    }

    /**
     * 检查符号是否已定义
     */
    public boolean isDefined(String name) {
        if (symbols.containsKey(name)) {
            return true;
        }
        if (parent != null) {
            return parent.isDefined(name);
        }
        return false;
    }

    /**
     * 创建子作用域
     *
     * @param scopeName 子作用域名称
     * @return 新的符号表
     */
    public SymbolTable createChildScope(String scopeName) {
        SymbolTable child = new SymbolTable(this, scopeName);
        children.put(scopeName, child);
        return child;
    }

    /**
     * 获取子作用域
     */
    public Optional<SymbolTable> getChildScope(String scopeName) {
        return Optional.ofNullable(children.get(scopeName));
    }

    /**
     * 获取当前作用域名称
     */
    public Optional<String> getScopeName() {
        return Optional.ofNullable(scopeName);
    }

    /**
     * 获取父作用域
     */
    public Optional<SymbolTable> getParent() {
        return Optional.ofNullable(parent);
    }

    /**
     * 获取所有符号的快照
     */
    public Map<String, Node> allSymbols() {
        return Map.copyOf(symbols);
    }

    /**
     * 检查是否为根作用域
     */
    public boolean isRoot() {
        return parent == null;
    }
}