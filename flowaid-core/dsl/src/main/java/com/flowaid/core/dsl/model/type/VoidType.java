package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;

/**
 * void 类型。
 * </br>
 * 用于表示方法没有返回值。
 */
public class VoidType extends Type {

    public VoidType(Range range, FileMeta fileMeta) {
        super(range, fileMeta);
    }

    @Override
    public String getTypeName() {
        return "void";
    }
}