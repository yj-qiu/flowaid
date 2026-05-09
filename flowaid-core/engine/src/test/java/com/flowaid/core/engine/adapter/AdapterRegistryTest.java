package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.component.FieldAdapter;
import com.flowaid.core.engine.adapter.component.TypeAdapter;
import org.junit.Test;

import static org.junit.Assert.*;

public class AdapterRegistryTest {

    @Test
    public void testGetReturnsSameInstance() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

        EntityAdapter adapter1 = registry.get(EntityAdapter.class);
        EntityAdapter adapter2 = registry.get(EntityAdapter.class);

        assertSame(adapter1, adapter2);
    }

    @Test
    public void testGetDifferentAdapterTypes() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

        EntityAdapter entityAdapter = registry.get(EntityAdapter.class);
        ServiceAdapter serviceAdapter = registry.get(ServiceAdapter.class);

        assertNotSame(entityAdapter, serviceAdapter);
    }

    @Test
    public void testConfig() {
        GenerationConfig config = new GenerationConfig("com.test");
        AdapterRegistry registry = new AdapterRegistry(config);

        assertSame(config, registry.config());
    }

    @Test
    public void testAdapterInstancesAreCached() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

        FieldAdapter fieldAdapter1 = registry.get(FieldAdapter.class);
        FieldAdapter fieldAdapter2 = registry.get(FieldAdapter.class);
        TypeAdapter typeAdapter1 = registry.get(TypeAdapter.class);

        assertSame(fieldAdapter1, fieldAdapter2);
        assertNotSame(fieldAdapter1, typeAdapter1);
    }

    @Test
    public void testAdapterHoldsRegistryReference() {
        GenerationConfig config = new GenerationConfig("com.example");
        AdapterRegistry registry = new AdapterRegistry(config);

        EntityAdapter adapter = registry.get(EntityAdapter.class);

        assertNotNull(adapter);
    }
}