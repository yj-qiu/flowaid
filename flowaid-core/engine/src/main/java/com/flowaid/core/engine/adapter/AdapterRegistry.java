package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GeneratorConfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AdapterRegistry {

    private final GeneratorConfig config;
    private final Map<Class<?>, TemplateAdapter<?, ?>> instances = new ConcurrentHashMap<>();

    public AdapterRegistry(GeneratorConfig config) {
        this.config = config;
    }

    public GeneratorConfig config() {
        return config;
    }

    @SuppressWarnings("unchecked")
    public <T extends TemplateAdapter<?, ?>> T get(Class<T> adapterClass) {
        return (T) instances.computeIfAbsent(adapterClass, clazz -> {
            try {
                return (TemplateAdapter<?, ?>) clazz.getDeclaredConstructor(AdapterRegistry.class).newInstance(this);
            } catch (Exception e) {
                throw new RuntimeException("Failed to create adapter: " + clazz.getName(), e);
            }
        });
    }
}
