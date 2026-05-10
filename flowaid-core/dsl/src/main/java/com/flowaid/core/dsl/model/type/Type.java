package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.Collections;
import java.util.List;

/**
 * 类型系统抽象基类。
 * </br>
 * 所有类型都继承自此类，包括：
 * <ul>
 *   <li>基础类型：{@link PrimitiveType}</li>
 *   <li>实体类型：{@link EntityType}</li>
 *   <li>枚举类型：{@link EnumType}</li>
 *   <li>泛型类型：{@link ListSetType}、{@link MapType}、{@link WildcardType}</li>
 *   <li>特殊类型：{@link VoidType}</li>
 * </ul>
 */
public abstract class Type extends Node {

    public Type(Range range, FileMeta fileMeta) {
        super(range, fileMeta);
    }

    /** 返回类型的字符串表示 */
    public abstract String getTypeName();

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }
}