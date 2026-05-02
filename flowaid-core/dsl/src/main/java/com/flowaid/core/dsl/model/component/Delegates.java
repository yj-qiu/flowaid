package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * 委托声明。
 *
 * 表示控制器端点委托给服务方法处理。
 *
 * DSL 示例：
 * <pre>
 * delegates: UserService.getUser
 * </pre>
 */
public class Delegates extends Node {

    private final Reference<ServiceFile> service;
    private final String method;

    public Delegates(Reference<ServiceFile> service, String method, Range range, Path filePath) {
        super(range, filePath);
        this.service = service;
        this.method = method;
    }

    @Override
    public List<Node> children() {
        return new ArrayList<>();
    }

    /** 服务引用 */
    public Reference<ServiceFile> service() {
        return service;
    }

    /** 方法名称 */
    public String method() {
        return method;
    }
}
