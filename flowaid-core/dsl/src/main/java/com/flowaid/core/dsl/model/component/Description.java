package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.Collections;
import java.util.List;

/**
 * 描述文本。
 * </br>
 * 用于记录服务、方法、控制器等的描述信息。
 */
public class Description extends Node {

    private final String value;

    public Description(String value, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.value = value;
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

    /** 描述文本内容（原始值，含引号） */
    public String value() {
        return value;
    }

    /** 描述文本内容（去掉引号） */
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
}