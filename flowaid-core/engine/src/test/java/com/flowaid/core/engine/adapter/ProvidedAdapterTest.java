package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.template.ProvidedData;
import org.junit.Test;

import static org.junit.Assert.*;

public class ProvidedAdapterTest {

    @Test
    public void testAdapt() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

        ProvidedAdapter adapter = new ProvidedAdapter(registry);
        ProvidedData result = adapter.adapt("order", null);

        assertEquals("com.example", result.basePackage());
    }
}