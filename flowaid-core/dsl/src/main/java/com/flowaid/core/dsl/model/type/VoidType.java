package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;

/**
 * void 类型。
 * </br>
 * 用于表示方法没有返回值。
 */
public class VoidType extends Type {

    public VoidType(Range range, Path filePath) {
        super(range, filePath);
    }

    @Override
    public String getTypeName() {
        return "void";
    }
}
