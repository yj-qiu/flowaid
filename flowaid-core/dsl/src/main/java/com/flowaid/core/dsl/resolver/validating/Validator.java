package com.flowaid.core.dsl.resolver.validating;

/**
 * 校验器接口。
 *
 * <h2>职责</h2>
 * <ul>
 *   <li>监听感兴趣的校验事件</li>
 *   <li>对事件进行语义校验</li>
 *   <li>向上下文添加诊断信息</li>
 * </ul>
 *
 * <h2>使用示例</h2>
 * <pre>
 *     public class MyValidator implements Validator {
 *         public String name() { return "MyValidator"; }
 *
 *         public void onEvent(ValidatingEvent event, ValidatingContext context) {
 *             if (event instanceof ValidatingEvent.EntityVisited e) {
 *                 // 校验逻辑
 *             }
 *         }
 *     }
 * </pre>
 */
public interface Validator {

    /**
     * 校验器名称
     */
    String name();

    /**
     * 处理校验事件
     */
    void onEvent(ValidatingEvent event, ValidatingContext context);
}