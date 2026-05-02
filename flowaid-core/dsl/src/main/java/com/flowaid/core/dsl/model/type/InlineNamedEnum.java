package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.List;

/**
 * 具名内联枚举。
 *
 * 对应 G4 语法：
 *     Identifier enumBody
 *
 * 这种情况比较罕见，但语法支持。
 * 用于定义一个有名字的内联枚举。
 */
public class InlineNamedEnum extends Type {

    private final String name;
    private final List<String> values;

    public InlineNamedEnum(String name, List<String> values, Range range, Path filePath) {
        super(range, filePath);
        this.name = name;
        this.values = List.copyOf(values);
    }

    @Override
    public List<Node> children() {
        return List.of();
    }

    @Override
    public String getTypeName() {
        return name;
    }

    public String name() {
        return name;
    }

    public List<String> values() {
        return values;
    }
}