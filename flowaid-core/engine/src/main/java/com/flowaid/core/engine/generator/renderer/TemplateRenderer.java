package com.flowaid.core.engine.generator.renderer;

public interface TemplateRenderer {

    /**
     * 渲染 Record 数据到模板。
     * <p>
     * 模板 ID 规则：Record 类名去掉 "Data" 后缀
     * 例如：EntityData → entity, ServiceImplData → serviceImpl
     *
     * @param data 待渲染的 Record 数据
     * @return 渲染后的字符串
     */
    String render(Record data);
}
