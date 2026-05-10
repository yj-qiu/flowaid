package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.List;

/**
 * Map 泛型类型。
 * </br>
 * DSL 示例：
 * <pre>
 * Map&lt;String, User&gt;
 * Map&lt;Integer, List&lt;Order&gt;&gt;
 * </pre>
 */
public class MapType extends Type {

    private final Type keyType;
    private final Type valueType;

    public MapType(Type keyType, Type valueType, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.keyType = keyType;
        this.valueType = valueType;
    }

    @Override
    public List<Node> children() {
        return List.of(keyType, valueType);
    }

    @Override
    public String getTypeName() {
        return "Map<" + keyType.getTypeName() + ", " + valueType.getTypeName() + ">";
    }

    /** 键类型 */
    public Type keyType() {
        return keyType;
    }

    /** 值类型 */
    public Type valueType() {
        return valueType;
    }
}