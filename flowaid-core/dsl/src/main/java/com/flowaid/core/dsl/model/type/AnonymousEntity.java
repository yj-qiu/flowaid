package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.List;

/**
 * 匿名内联实体。
 *
 * 对应 G4 语法：
 *     entityBody
 *
 * 即没有名字的实体定义，如：
 *     field: { name: String, age: Integer }
 */
public class AnonymousEntity extends Type {

    private final int anonymousId;
    private final List<FieldDeclaration> fields;

    public AnonymousEntity(List<FieldDeclaration> fields, Range range, Path filePath) {
        this(-1, fields, range, filePath);
    }

    public AnonymousEntity(int anonymousId, List<FieldDeclaration> fields, Range range, Path filePath) {
        super(range, filePath);
        this.anonymousId = anonymousId;
        this.fields = List.copyOf(fields);
    }

    @Override
    public List<Node> children() {
        return new java.util.ArrayList<>(fields);
    }

    @Override
    public String getTypeName() {
        if (anonymousId > 0) {
            return "AnonymousEntity" + anonymousId;
        }
        return "anonymousEntity";
    }

    public int anonymousId() {
        return anonymousId;
    }

    public List<FieldDeclaration> fields() {
        return fields;
    }

    public boolean hasAssignedId() {
        return anonymousId > 0;
    }
}