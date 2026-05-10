package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;

import java.util.ArrayList;
import java.util.List;

/**
 * 委托声明。
 * </br>
 * 表示控制器端点委托给服务方法处理。
 * </br>
 * DSL 示例：
 * <pre>
 * delegates: UserService.getUser
 * </pre>
 */
public class Delegates extends Node {

    private final Reference<ServiceFile> service;
    private final Reference<MethodDeclaration> method;

    public Delegates(Reference<ServiceFile> service, Reference<MethodDeclaration> method, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.service = service;
        this.method = method;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (service != null) children.add(service);
        if (method != null) children.add(method);
        return children;
    }

    /** 服务引用 */
    public Reference<ServiceFile> service() {
        return service;
    }

    /** 方法名称 */
    public Reference<MethodDeclaration> method() {
        return method;
    }
}