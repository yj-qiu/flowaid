package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * 实体类型（Entity Type）。
 *
 * 表示对实体的引用，有三种形态：
 * <ul>
 *   <li>引用：{@code User} → 引用已定义的实体（需 LinkingPass 消解）</li>
 *   <li>具名内联：{@code UserEntity { name: String }} → 带字段的内联定义</li>
 *   <li>匿名内联：{@code { name: String, age: Integer }} → 无名字的内联定义</li>
 * </ul>
 */
public class EntityType extends Type {

    private final String identifier;
    private Reference<EntityFile> reference;
    private final List<FieldDeclaration> inlineFields;

    public EntityType(String identifier, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.reference = null;
        this.inlineFields = List.of();
    }

    public EntityType(String identifier, List<FieldDeclaration> inlineFields, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.reference = null;
        this.inlineFields = List.copyOf(inlineFields);
    }

    public EntityType(Reference<EntityFile> reference, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = reference.rawText();
        this.reference = reference;
        this.inlineFields = List.of();
}

    public EntityType(List<FieldDeclaration> inlineFields, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = null;
        this.reference = null;
        this.inlineFields = List.copyOf(inlineFields);
    }

    @Override
    public List<Node> children() {
        return new ArrayList<>(inlineFields);
    }

    @Override
    public String getTypeName() {
        if (isReference()) {
            return reference.rawText();
        }
        if (identifier != null) {
            return identifier;
        }
        return fieldsSignature();
    }

    /** 实体名称（具名内联时） */
    public Optional<String> identifier() {
        return Optional.ofNullable(identifier);
    }

    /** 实体引用（引用形态时，LinkingPass 后有值） */
    public Optional<Reference<EntityFile>> reference() {
        return Optional.ofNullable(reference);
    }

    /**
     * 用于内联对象的自动提升，仅供 LinkingPass 在模块内调用，禁止在其他位置使用
     */
    public void setReference(Reference<EntityFile> reference) {
        this.reference = reference;
    }

    /** 内联字段（内联形态时） */
    public List<FieldDeclaration> inlineFields() {
        return inlineFields;
    }

    /** 是否为内联实体 */
    public boolean isInline() {
        return !inlineFields.isEmpty();
    }

    /** 是否为引用形态 */
    public boolean isReference() {
        return reference != null;
    }

    /** 是否为匿名内联 */
    public boolean isAnonymous() {
        return identifier == null && reference == null;
    }

    /**
     * 生成用于提升的标识符
     * 具名内联：直接使用名称
     * 匿名内联：基于字段语义内容的哈希
     */
    public String promotedIdentifier(String moduleName) {
        return moduleName + "$" + Objects.requireNonNullElseGet(identifier, this::fieldsSignature);
    }

    /**
     * 字段签名：用于计算匿名内联类型的唯一标识
     */
    private String fieldsSignature() {
        int hash = 17;
        for (FieldDeclaration field : inlineFields) {
            hash = 31 * hash + field.identifier().hashCode();
            hash = 31 * hash + typeSignature(field.type());
        }
        return String.valueOf(Math.abs(hash));
    }

    private int typeSignature(Type type) {
        if (type == null) {
            return 0;
        }
        if (type instanceof EntityType entityType) {
            return entityType.getTypeName().hashCode();
        }
        if (type instanceof EnumType enumType) {
            return enumType.getTypeName().hashCode();
        }
        return type.getTypeName().hashCode();
    }
}
