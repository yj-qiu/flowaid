package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.List;

/**
 * List 或 Set 泛型类型。
 * </br>
 * DSL 示例：
 * <pre>
 * List&lt;User&gt;
 * Set&lt;String&gt;
 * </pre>
 */
public class ListSetType extends Type {

    private final String rawType;
    private final Type elementType;

    public ListSetType(String rawType, Type elementType, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.rawType = rawType;
        this.elementType = elementType;
    }

    @Override
    public List<Node> children() {
        return List.of(elementType);
    }

    @Override
    public String getTypeName() {
        return rawType + "<" + elementType.getTypeName() + ">";
    }

    /** 原始类型名称（List 或 Set） */
    public String rawType() {
        return rawType;
    }

    /** 元素类型 */
    public Type elementType() {
        return elementType;
    }

    /** 是否为 List */
    public boolean isList() {
        return rawType.equals("List");
    }

    /** 是否为 Set */
    public boolean isSet() {
        return rawType.equals("Set");
    }
}