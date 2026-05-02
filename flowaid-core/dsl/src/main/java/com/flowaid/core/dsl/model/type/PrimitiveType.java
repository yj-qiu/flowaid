package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;

/**
 * 基础类型（Primitive Type）。
 *
 * DSL 中内置的基础类型包括：
 * <ul>
 *   <li>String - 字符串</li>
 *   <li>Integer - 整数</li>
 *   <li>Long - 长整数</li>
 *   <li>Boolean - 布尔值</li>
 *   <li>Double - 双精度浮点数</li>
 * </ul>
 */
public class PrimitiveType extends Type {

    private final String typeName;

    public PrimitiveType(String typeName, Range range, Path filePath) {
        super(range, filePath);
        this.typeName = typeName;
    }

    @Override
    public String getTypeName() {
        return typeName;
    }
}
