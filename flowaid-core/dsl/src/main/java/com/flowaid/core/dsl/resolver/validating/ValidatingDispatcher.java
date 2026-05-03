package com.flowaid.core.dsl.resolver.validating;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 事件分发器。
 *
 * <h2>职责</h2>
 * <ul>
 *   <li>维护事件类型到校验器的映射</li>
 *   <li>将事件分发给对应的校验器</li>
 * </ul>
 *
 * <h2>使用示例</h2>
 * <pre>
 *     ValidatingDispatcher dispatcher = new ValidatingDispatcher();
 *     dispatcher.register(EntityVisited.class, new MyValidator());
 *     dispatcher.dispatch(new ValidatingEvent.EntityVisited(entity, context));
 * </pre>
 */
public class ValidatingDispatcher {

    private final Map<Class<? extends ValidatingEvent>, List<Validator>> listeners = new HashMap<>();

    /**
     * 注册校验器
     */
    public void register(Validator validator) {
    }

    /**
     * 注册事件与校验器的关联
     */
    public void register(Class<? extends ValidatingEvent> eventType, Validator validator) {
        listeners.computeIfAbsent(eventType, k -> new java.util.ArrayList<>()).add(validator);
    }

    /**
     * 分发事件
     */
    public void dispatch(ValidatingEvent event) {
        List<Validator> handlers = listeners.get(event.getClass());
        if (handlers != null) {
            for (Validator handler : handlers) {
                handler.onEvent(event, event.context());
            }
        }
    }

    /**
     * 获取已注册的事件类型
     */
    public java.util.Set<Class<? extends ValidatingEvent>> registeredEventTypes() {
        return listeners.keySet();
    }
}