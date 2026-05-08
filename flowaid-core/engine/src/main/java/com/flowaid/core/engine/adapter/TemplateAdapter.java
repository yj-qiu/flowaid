package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.core.Node;

/**
 * 模板适配器，将 DSL 模型转换为模板数据 Record。
 * <p>
 * 负责将 {@link com.flowaid.core.dsl.model.definition} 中的各种 File 对象
 * 转换为 {@link com.flowaid.core.engine.template} 中对应的 Data Record。
 *
 * @param <S> 源类型（DSL 模型，如 EntityFile, ControllerFile 等）
 * @param <T> 目标类型（模板数据 Record，如 EntityData, ControllerData 等）
 */
public interface TemplateAdapter<S extends Node, T extends Record> {

    /**
     * 将 DSL 模型转换为模板数据 Record。
     *
     * @param moduleName 模块名称
     * @param source DSL 模型对象
     * @return 模板数据 Record
     */
    T adapt(String moduleName, S source);
}
