package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

/**
 * 枚举文件，对应 DSL 中的 enum 关键字。
 *
 * DSL 示例：
 * <pre>
 * enum OrderStatus [ CREATED, PAID, SHIPPED, COMPLETED, CANCELLED ]
 * </pre>
 */
public class EnumFile extends FlowaidFile {

    private final String identifier;
    private final List<String> enumBody;

    public EnumFile(String identifier, List<String> enumBody, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.enumBody = List.copyOf(enumBody);
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

    /** 枚举名称 */
    public String identifier() {
        return identifier;
    }

    /** 枚举值列表 */
    public List<String> enumBody() {
        return enumBody;
    }
}
