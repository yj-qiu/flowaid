package com.flowaid.core.engine.generator.renderer;

/**
 * 模板提供者，负责模板的注册与获取。
 * <p>
 * 工作流程：
 * <ol>
 *   <li>外部通过 {@link #provide(String, Object)} 注入模板（ID → 模板）</li>
 *   <li>渲染器通过 {@link #get(String)} 根据 ID 获取对应模板</li>
 * </ol>
 *
 * @param <T> 模板类型，如 FreeMarker 的 Template
 */
public interface TemplateProvider<T> {

    /**
     * 注册模板。
     *
     * @param name     模板 ID（如 entity, controller）
     * @param template 模板对象
     */
    void provide(String name, T template);

    /**
     * 获取模板。
     *
     * @param name 模板 ID
     * @return 模板对象
     * @throws RuntimeException 如果模板不存在
     */
    T get(String name);
}
