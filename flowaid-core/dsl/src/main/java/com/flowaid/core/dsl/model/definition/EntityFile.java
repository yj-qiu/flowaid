package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 实体文件，对应 DSL 中的 entity 关键字。
 *
 * DSL 示例：
 * <pre>
 * entity Order {
 *     id: String;
 *     userId: String;
 *     status: OrderStatus;
 *     totalAmount: Long;
 *     createdAt: String;
 * }
 * </pre>
 */
public class EntityFile extends FlowaidFile {

    private final Reference<EntityFile> extends_;
    private final List<FieldDeclaration> entityBody;

    public EntityFile(String identifier, Reference<EntityFile> extends_, List<FieldDeclaration> entityBody, Range range, FileMeta fileMeta) {
        super(identifier, range, fileMeta);
        this.extends_ = extends_;
        this.entityBody = List.copyOf(entityBody);
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (extends_ != null) children.add(extends_);
        children.addAll(entityBody);
        return children;
    }

    /** 父实体引用（extends） */
    public Optional<Reference<EntityFile>> extends_() {
        return Optional.ofNullable(extends_);
    }

    /** 字段列表 */
    public List<FieldDeclaration> entityBody() {
        return entityBody;
    }
}