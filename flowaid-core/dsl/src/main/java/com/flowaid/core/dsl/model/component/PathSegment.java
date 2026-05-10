package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.Collections;
import java.util.List;

/**
 * HTTP 路径段。
 * </br>
 * 分为普通路径段和变量路径段：
 * <ul>
 *   <li>普通路径段：如 "users", "orders"</li>
 *   <li>变量路径段：如 "id", "orderId"（isVariable = true）</li>
 * </ul>
 *
 * DSL 示例：
 * <pre>
 * /users/{id}/orders/{orderId}
 *        ^^^          ^^^^
 *        变量段        变量段
 * </pre>
 */
public class PathSegment extends Node {

    private final String value;
    private final boolean isVariable;

    public PathSegment(String value, boolean isVariable, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.value = value;
        this.isVariable = isVariable;
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

    /** 路径段的值 */
    public String value() {
        return value;
    }

    /** 是否为路径变量（如 {id}） */
    public boolean isVariable() {
        return isVariable;
    }
}