package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.GenerationException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AdapterRegistry {

    private final GenerationConfig config;
    private final Map<Class<?>, TemplateAdapter<?, ?>> instances = new ConcurrentHashMap<>();

    public AdapterRegistry(GenerationConfig config) {
        this.config = config;
    }

    public GenerationConfig config() {
        return config;
    }

    @SuppressWarnings("unchecked")
    public <T extends TemplateAdapter<?, ?>> T get(Class<T> adapterClass) {
        T instance = (T) instances.get(adapterClass);
        if (instance == null) {
            synchronized (this) {
                instance = (T) instances.get(adapterClass);
                if (instance == null) {
                    try {
                        instance = adapterClass.getDeclaredConstructor(AdapterRegistry.class).newInstance(this);
                    } catch (Exception e) {
                        throw new GenerationException("Failed to create adapter: " + adapterClass.getName(), e);
                    }
                    instances.put(adapterClass, instance);
                }
            }
        }
        return instance;
    }
}
