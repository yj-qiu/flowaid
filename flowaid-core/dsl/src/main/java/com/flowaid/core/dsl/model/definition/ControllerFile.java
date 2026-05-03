package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.Path;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.ArrayList;
import java.util.List;

/**
 * 控制器文件，对应 DSL 中的 controller 关键字。
 *
 * DSL 示例：
 * <pre>
 * controller OrderController {
 *     description: "订单控制器";
 *     basePath: /api/v1/orders;
 *
 *     endpoint GET /:id : Order;
 *     endpoint POST / : Order {}
 *     endpoint PUT /:id/status : void;
 * }
 * </pre>
 */
public class ControllerFile extends FlowaidFile {

    private final String identifier;
    private final Description description;
    private final Path basePath;
    private final List<EndpointDeclaration> endpoints;

    public ControllerFile(String identifier, Description description, Path basePath,
                        List<EndpointDeclaration> endpoints, Range range, java.nio.file.Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.description = description;
        this.basePath = basePath;
        this.endpoints = List.copyOf(endpoints);
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (description != null) children.add(description);
        if (basePath != null) children.add(basePath);
        children.addAll(endpoints);
        return children;
    }

    /** 控制器名称 */
    public String identifier() {
        return identifier;
    }

    /** 控制器描述 */
    public Description description() {
        return description;
    }

    /** 基础路径 */
    public Path basePath() {
        return basePath;
    }

    /** 端点列表 */
    public List<EndpointDeclaration> endpoints() {
        return endpoints;
    }
}
