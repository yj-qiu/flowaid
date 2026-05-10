package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.type.Type;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 方法声明。
 * </br>
 * DSL 示例：
 * <pre>
 * method create(request: CreateOrderRequest): Order {
 *     description: "创建新订单"
 *     business: "验证库存，创建订单记录"
 *     calls: [InventoryService.checkStock]
 * }
 * </pre>
 */
public class MethodDeclaration extends Node {

    private final String identifier;
    private final List<Parameter> parameterList;
    private final Type returnType;
    private final Description description;
    private final Business business;
    private final List<CallReference> callReferenceList;

    public MethodDeclaration(String identifier, List<Parameter> parameterList, Type returnType,
                            Description description, Business business, List<CallReference> callReferenceList,
                            Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.identifier = identifier;
        this.parameterList = List.copyOf(parameterList);
        this.returnType = returnType;
        this.description = description;
        this.business = business;
        this.callReferenceList = List.copyOf(callReferenceList);
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>(parameterList);
        if (returnType != null) children.add(returnType);
        if (description != null) children.add(description);
        if (business != null) children.add(business);
        children.addAll(callReferenceList);
        return children;
    }

    /** 方法名称 */
    public String identifier() {
        return identifier;
    }

    /** 参数列表 */
    public List<Parameter> parameterList() {
        return parameterList;
    }

    /** 返回类型 */
    public Type returnType() {
        return returnType;
    }

    /** 方法描述 */
    public Optional<Description> description() {
        return Optional.ofNullable(description);
    }

    /** 业务逻辑描述 */
    public Optional<Business> business() {
        return Optional.ofNullable(business);
    }

    /** 调用的其他服务方法列表 */
    public List<CallReference> callReferenceList() {
        return callReferenceList;
    }
}