package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.List;
import java.util.Optional;

/**
 * 通配符类型。
 * </br>
 * DSL 示例：
 * <pre>
 * ? extends Number
 * ? super Integer
 * ?
 * </pre>
 */
public class WildcardType extends Type {

    private final String kind;
    private final Type boundType;

    public WildcardType(String kind, Type boundType, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.kind = kind;
        this.boundType = boundType;
    }

    @Override
    public List<Node> children() {
        if (boundType != null) {
            return List.of(boundType);
        }
        return List.of();
    }

    @Override
    public String getTypeName() {
        if (kind == null) return "?";
        return "? " + kind + " " + boundType.getTypeName();
    }

    /** 通配符种类（extends 或 super） */
    public Optional<String> kind() {
        return Optional.ofNullable(kind);
    }

    /** 边界类型 */
    public Optional<Type> boundType() {
        return Optional.ofNullable(boundType);
    }
}