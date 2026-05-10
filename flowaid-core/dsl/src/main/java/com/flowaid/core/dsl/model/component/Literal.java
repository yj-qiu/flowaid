package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.EnumFile;

import java.util.ArrayList;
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

    public Literal(Reference<EnumFile> enumFile, String value, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.enumFile = enumFile;
        this.value = value;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (enumFile != null) children.add(enumFile);
        return children;
    }

    /** 字面量文本值（原始值，含引号） */
    public String value() {
        return value;
    }

    /** 字面量文本值（去掉引号） */
    public String unquotedValue() {
        if (value == null || value.length() < 2) {
            return value;
        }
        char first = value.charAt(0);
        char last = value.charAt(value.length() - 1);
        if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }

    public Reference<EnumFile> enumFile() {
        return enumFile;
    }
}