package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

/**
 * 字面量值。
 *
 * 用于表示字段默认值、参数默认值等。
 *
 * DSL 示例：
 * <pre>
 * name: String = "default"
 * timeout: Long = 3000
 * </pre>
 */
public class Literal extends Node {

    private final String value;

    public Literal(String value, Range range, Path filePath) {
        super(range, filePath);
        this.value = value;
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

    /** 字面量文本值 */
    public String value() {
        return value;
    }
}
