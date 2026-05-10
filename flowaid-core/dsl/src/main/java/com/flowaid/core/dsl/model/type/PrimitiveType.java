package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;

/**
 * 基础类型（Primitive Type）。
 *
 * FlowaidDSL 中内置的基础类型包括：
 * <ul>
 *   <li>String - 字符串</li>
 *   <li>Integer - 整数</li>
 *   <li>Long - 长整数</li>
 *   <li>Boolean - 布尔值</li>
 *   <li>Double - 双精度浮点数</li>
 *   <li>Float - 单精度浮点数</li>
 *   <li>BigDecimal - 大整数</li>
 *   <li>LocalDate - 日期</li>
 *   <li>LocalDateTime - 日期时间</li>
 *   <li>LocalTime - 时间</li>
 *   <li>Date - 旧版日期</li>
 *   <li>Object - 对象</li>
 * </ul>
 */
public class PrimitiveType extends Type {

    private final String typeName;

    public PrimitiveType(String typeName, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.typeName = typeName;
    }

    @Override
    public String getTypeName() {
        return typeName;
    }
}