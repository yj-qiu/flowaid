package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.Collections;
import java.util.List;

/**
 * 业务逻辑描述。
 * </br>
 * 使用自然语言描述方法的业务逻辑，用于文档生成和业务理解。
 * </br>
 * DSL 示例：
 * <pre>
 * business: "验证库存，创建订单记录，发送通知"
 * </pre>
 */
public class Business extends Node {

    private final String value;

    public Business(String value, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.value = value;
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

    /** 业务描述文本（原始值，含引号） */
    public String value() {
        return value;
    }

    /** 业务描述文本（去掉引号） */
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