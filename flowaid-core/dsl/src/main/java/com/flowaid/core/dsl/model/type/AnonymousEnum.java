package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.List;

/**
 * 匿名内联枚举。
 *
 * 对应 G4 语法：
 *     enumBody
 *
 * 即没有名字的枚举定义，如：
 *     field: [Red, Green, Blue]
 *
 * 这种枚举天然是完整的，无需 Linking 消解。
 */
public class AnonymousEnum extends Type {

    private final List<String> values;

    public AnonymousEnum(List<String> values, Range range, Path filePath) {
        super(range, filePath);
        this.values = List.copyOf(values);
    }

    @Override
    public List<Node> children() {
        return List.of();
    }

    @Override
    public String getTypeName() {
        return "anonymousEnum";
    }

    public List<String> values() {
        return values;
    }
}