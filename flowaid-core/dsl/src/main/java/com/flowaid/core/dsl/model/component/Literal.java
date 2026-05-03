package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.type.EnumType;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 字面量值。
 * </br>
 * 用于表示字段默认值、参数默认值等。
 * </br>
 * DSL 示例：
 * <pre>
 * name: String = "default"
 * timeout: Long = 3000
 * </pre>
 */
public class Literal extends Node {

    private final Reference<EnumFile> enumFile;
    private final String value;

    public Literal(Reference<EnumFile> enumFile, String value, Range range, Path filePath) {
        super(range, filePath);
        this.enumFile = enumFile;
        this.value = value;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (enumFile != null) children.add(enumFile);
        return children;
    }

    /** 字面量文本值 */
    public String value() {
        return value;
    }

    public Reference<EnumFile> enumFile() {
        return enumFile;
    }
}
