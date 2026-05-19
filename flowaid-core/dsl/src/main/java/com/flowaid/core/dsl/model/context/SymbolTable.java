package com.flowaid.core.dsl.model.context;

import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.core.Node;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * 符号表，用于存储和解析标识符到节点的映射。
 *
 * <h2>设计：层级命名空间（Hierarchical Namespace）</h2>
 * <ul>
 *   <li>支持父作用域指针，实现向上递归查找</li>
 *   <li>支持多段路径解析（resolvePath），处理 A.B.C 形式</li>
 * </ul>
 *
 * <h2>作用域层级</h2>
 * <ol>
 *   <li>Global Scope (Root) - 存储所有 Module</li>
 *   <li>Module Scope - 存储模块下的 Service, Entity, Controller</li>
 *   <li>Service/Entity Scope - 存储 Method 或 Field</li>
 * </ol>
 *
 * <h2>功能</h2>
 * <ol>
 *   <li>定义（define）：将标识符注册到当前作用域</li>
 *   <li>解析（resolve）：向上递归查找标识符</li>
 *   <li>路径解析（resolvePath）：处理多段路径，如 Module.Service.Method</li>
 *   <li>作用域管理：支持创建带父引用的子作用域</li>
 * </ol>
 */
public class SymbolTable {

    private final String scopeName;
    private final Map<String, Node> symbols = new HashMap<>();
    private final Map<String, SymbolTable> children = new HashMap<>();
    private final SymbolTable parent;

    /**
     * 创建根作用域
     */
    private SymbolTable() {
        this("root", null);
    }

    /**
     * 创建带名称的作用域
     */
    private SymbolTable(String scopeName, SymbolTable parent) {
        this.scopeName = scopeName;
        this.parent = parent;
    }

    /**
     * 根作用域工厂方法
     */
    public static SymbolTable newRoot() {
        return new SymbolTable();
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
     * 解析符号到节点，向上递归查找父作用域
     *
     * @param name 标识符名称
     * @return 对应的节点（如果存在）
     */
    public Optional<Node> resolve(String name) {
        return resolveWithParent(name, true);
    }

    /**
     * 解析符号到节点
     *
     * @param name 标识符名称
     * @param searchParent 是否向上查找父作用域
     * @return 对应的节点（如果存在）
     */
    public Optional<Node> resolve(String name, boolean searchParent) {
        return resolveWithParent(name, searchParent);
    }

    private Optional<Node> resolveWithParent(String name, boolean searchParent) {
        if (symbols.containsKey(name)) {
            return Optional.ofNullable(symbols.get(name));
        }
        if (searchParent && parent != null) {
            return parent.resolve(name, true);
        }
        return Optional.empty();
    }

    /**
     * 解析多段路径（如 ["UserModule", "UserService", "save"]）
     * </br>
     * 工作原理：
     * <ol>
     *  <li>第一段在当前作用域定位节点</li>
     *  <li>如果还有更多段，尝试获取该节点对应的子作用域继续查找</li>
     * </ol>
     * 可以用于查找{@link CallReference}或{@link Delegates}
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
        return symbols.containsKey(name);
    }

    /**
     * 创建子作用域
     *
     * @param scopeName 子作用域名称
     * @return 新的符号表
     */
    public SymbolTable createChildScope(String scopeName) {
        SymbolTable child = new SymbolTable(scopeName, this);
        children.put(scopeName, child);
        return child;
    }

    /**
     * 获取父作用域
     */
    public SymbolTable getParent() {
        return parent;
    }

    /**
     * 获取所有子作用域名称
     */
    public Set<String> getChildScopeNames() {
        return children.keySet();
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
     * 获取所有符号的快照
     */
    public Map<String, Node> allSymbols() {
        return Map.copyOf(symbols);
    }

    /**
     * 检查是否为根作用域
     */
    public boolean isRoot() {
        return this.scopeName.equals("root");
    }
}