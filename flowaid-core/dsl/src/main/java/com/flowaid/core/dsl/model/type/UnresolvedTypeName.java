package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

/**
 * 未解析类型名（延迟绑定中间状态）。
 *
 * 在 Discovery Pass 阶段，解析器遇到标识符（如 "User", "String"）时，
 * 不知道它是内置类型还是自定义实体，因此创建此中间状态。
 *
 * 在 Linking Pass 阶段，TypeResolver 会将其转换为：
 * - PrimitiveType（如 "String", "Integer"）
 * - EntityType(Reference<EntityFile>)（如 "User"）
 *
 * 设计原则："先收集，后定性"
 */
public class UnresolvedTypeName extends Type {

    private final String name;

    public UnresolvedTypeName(String name, Range range, Path filePath) {
        super(range, filePath);
        this.name = name;
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

    @Override
    public String getTypeName() {
        return name;
    }

    public String name() {
        return name;
    }
}