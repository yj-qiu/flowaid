package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 服务文件，对应 DSL 中的 service 关键字。
 *
 * DSL 示例：
 * <pre>
 * service OrderService extends BaseService {
 *     "订单核心服务"
 *
 *     method create(request: CreateOrderRequest): Order {
 *         description: "创建新订单"
 *         business: "验证库存，创建订单记录"
 *         calls: [InventoryService.checkStock, UserService.validate]
 *     }
 * }
 * </pre>
 */
public class ServiceFile extends FlowaidFile {

    private final String identifier;
    private final Reference<ServiceFile> extends_;
    private final Description description;
    private final List<MethodDeclaration> methods;

    public ServiceFile(String identifier, Reference<ServiceFile> extends_, Description description,
                       List<MethodDeclaration> methods, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.extends_ = extends_;
        this.description = description;
        this.methods = List.copyOf(methods);
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (extends_ != null && extends_.isResolved()) {
            children.add(extends_.target());
        }
        if (description != null) children.add(description);
        children.addAll(methods);
        return children;
    }

    /** 服务名称 */
    public String identifier() {
        return identifier;
    }

    /** 父服务引用（extends） */
    public Optional<Reference<ServiceFile>> extends_() {
        return Optional.ofNullable(extends_);
    }

    /** 服务描述 */
    public Optional<Description> description() {
        return Optional.ofNullable(description);
    }

    /** 方法列表 */
    public List<MethodDeclaration> methods() {
        return methods;
    }
}
