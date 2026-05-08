package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.EnumFile;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * 枚举类型（Enum Type）。
 * </br>
 * 表示对枚举的引用，有三种形态：
 * <ul>
 *   <li>引用：{@code OrderStatus} → 引用已定义的枚举（需 LinkingPass 消解）</li>
 *   <li>具名内联：{@code Status [ ACTIVE, INACTIVE ]} → 带名字的内联枚举</li>
 *   <li>匿名内联：{@code [ ACTIVE, INACTIVE ]} → 无名字的内联枚举</li>
 * </ul>
 */
public class EnumType extends Type {

    private final String identifier;
    private Reference<EnumFile> reference;
    private final List<String> inlineValues;

    public EnumType(String identifier, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.reference = null;
        this.inlineValues = List.of();
    }

    public EnumType(String identifier, List<String> inlineValues, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.reference = null;
        this.inlineValues = List.copyOf(inlineValues);
    }

    public EnumType(Reference<EnumFile> reference, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = reference.rawText();
        this.reference = reference;
        this.inlineValues = List.of();
    }

    public EnumType(List<String> inlineValues, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = null;
        this.reference = null;
        this.inlineValues = inlineValues;
    }

    @Override
    public String getTypeName() {
        if (identifier != null) {
            return identifier;
        }
        if (reference != null) {
            return reference.rawText();
        }
        return "anonymousEnum";
    }

    /** 枚举名称（具名内联时） */
    public Optional<String> identifier() {
        return Optional.ofNullable(identifier);
    }

    /** 枚举引用（引用形态时，LinkingPass 后有值） */
    public Optional<Reference<EnumFile>> reference() {
        return Optional.ofNullable(reference);
    }

    /**
     * 用于内联枚举自动提升，仅供 LinkingPass 在模块内调用，禁止在其他位置使用
     */
    public void setReference(Reference<EnumFile> reference) {
        this.reference = reference;
    }

    /** 内联值列表（内联形态时） */
    public List<String> inlineValues() {
        return inlineValues;
    }

    /** 是否为内联枚举 */
    public boolean isInline() {
        return !inlineValues.isEmpty();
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
     * 具名内联：moduleName$名称
     * 匿名内联：基于内联值语义内容的哈希
     */
    public String promotedIdentifier(String moduleName) {
        if (isReference()) {
            return reference.rawText();
        }
        if (identifier != null) {
            return moduleName + "$" + identifier;
        }
        return moduleName + "$" + valuesSignature();
    }

    private String valuesSignature() {
        int hash = 17;
        for (String value : inlineValues) {
            hash = 31 * hash + value.hashCode();
        }
        return String.valueOf(Math.abs(hash));
    }
}
