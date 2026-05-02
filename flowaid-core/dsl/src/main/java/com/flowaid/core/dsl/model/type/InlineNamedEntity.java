package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.List;

/**
 * 具名内联实体。
 *
 * 对应 G4 语法：
 *     Identifier entityBody
 *
 * 如：
 *     UserEntity { name: String, age: Integer }
 */
public class InlineNamedEntity extends Type {

    private final String originalName;
    private final List<FieldDeclaration> fields;

    public InlineNamedEntity(String name, List<FieldDeclaration> fields, Range range, Path filePath) {
        super(range, filePath);
        this.originalName = name;
        this.fields = List.copyOf(fields);
    }

    @Override
    public List<Node> children() {
        return new java.util.ArrayList<>(fields);
    }

    @Override
    public String getTypeName() {
        return originalName;
    }

    public String originalName() {
        return originalName;
    }

    public List<FieldDeclaration> fields() {
        return fields;
    }
}