package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.enumeration.HttpMethod;
import com.flowaid.core.dsl.model.type.Type;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * HTTP 端点声明。
 * </br>
 * DSL 示例：
 * <pre>
 * endpoint GET /users/:id : User{}
 * endpoint POST /users : User{}
 * endpoint PUT /users/:id/status : void{}
 * </pre>
 */
public class EndpointDeclaration extends Node {

    private final HttpMethod httpMethod;
    private final Path path;
    private final List<Parameter> parameterList;
    private final Type returnType;
    private final Description description;
    private final Delegates delegates;

    public EndpointDeclaration(HttpMethod httpMethod, Path path, List<Parameter> parameterList,
                              Type returnType, Description description, Delegates delegates,
                              Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.httpMethod = httpMethod;
        this.path = path;
        this.parameterList = List.copyOf(parameterList);
        this.returnType = returnType;
        this.description = description;
        this.delegates = delegates;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (path != null) children.add(path);
        children.addAll(parameterList);
        if (returnType != null) children.add(returnType);
        if (description != null) children.add(description);
        if (delegates != null) children.add(delegates);
        return children;
    }

    /** HTTP 方法（GET, POST, PUT, DELETE 等） */
    public HttpMethod httpMethod() {
        return httpMethod;
    }

    /** HTTP 路径 */
    public Path path() {
        return path;
    }

    /** 参数列表 */
    public List<Parameter> parameterList() {
        return parameterList;
    }

    /** 返回类型 */
    public Type returnType() {
        return returnType;
    }

    /** 端点描述 */
    public Optional<Description> description() {
        return Optional.ofNullable(description);
    }

    /** 委托的服务方法 */
    public Optional<Delegates> delegates() {
        return Optional.ofNullable(delegates);
    }

    /**
     * 端点标识符：HTTP方法_路径
     * TODO: 当前标识符不语义化（如 GET_/users/{id}），需要改为语义化的方法名
     *       考虑方案：
     *       1. 基于 description/business 注释生成语义化名称
     *       2. 或在 DSL 中显式指定方法名
     *       3. 这影响到 request 内联类型的命名（方法名+Request）
     */
    public String identifier() {
        return httpMethod + "_" + path;
    }
}