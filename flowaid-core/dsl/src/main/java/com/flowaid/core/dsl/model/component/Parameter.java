package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import com.flowaid.core.dsl.model.type.Type;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 参数声明。
 * </br>
 * DSL 示例：
 * <pre>
 * method create(request: @RequestBody CreateOrderRequest, id: @PathVariable String = "default"): Order
 * </pre>
 */
public class Parameter extends Node {

    private final ParameterAnnotation parameterAnnotation;
    private final String identifier;
    private final Type parameterType;
    private final Literal defaultValue;

    public Parameter(ParameterAnnotation parameterAnnotation, String identifier, Type parameterType,
                    Literal defaultValue, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.parameterAnnotation = parameterAnnotation;
        this.identifier = identifier;
        this.parameterType = parameterType;
        this.defaultValue = defaultValue;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (parameterType != null) children.add(parameterType);
        if (defaultValue != null) children.add(defaultValue);
        return children;
    }

    /** 参数注解（如 @RequestBody, @PathVariable） */
    public Optional<ParameterAnnotation> parameterAnnotation() {
        return Optional.ofNullable(parameterAnnotation);
    }

    /** 参数名称 */
    public String identifier() {
        return identifier;
    }

    /** 参数类型 */
    public Type parameterType() {
        return parameterType;
    }

    /** 默认值 */
    public Optional<Literal> defaultValue() {
        return Optional.ofNullable(defaultValue);
    }
}