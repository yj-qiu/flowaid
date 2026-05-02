package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.type.Type;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 字段声明。
 *
 * DSL 示例：
 * <pre>
 * entity Order {
 *     id: String
 *     userId: String = "default_user"
 *     status: OrderStatus
 * }
 * </pre>
 */
public class FieldDeclaration extends Node {

    private final String identifier;
    private final Type type;
    private final Literal defaultValue;

    public FieldDeclaration(String identifier, Type type, Literal defaultValue, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.type = type;
        this.defaultValue = defaultValue;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (type != null) {
            children.add(type);
        }
        if (defaultValue != null) {
            children.add(defaultValue);
        }
        return children;
    }

    /** 字段名称 */
    public String identifier() {
        return identifier;
    }

    /** 字段类型 */
    public Type type() {
        return type;
    }

    /** 默认值 */
    public Optional<Literal> defaultValue() {
        return Optional.ofNullable(defaultValue);
    }
}
