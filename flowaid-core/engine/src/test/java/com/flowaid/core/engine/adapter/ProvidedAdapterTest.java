package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.template.ProvidedData;
import org.junit.Test;

import static org.junit.Assert.*;

public class ProvidedAdapterTest {

    @Test
    public void testAdaptReturnsProvidedDataWithTemplateName() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));
        ProvidedAdapter adapter = new ProvidedAdapter(registry);
        ProvidedData result = adapter.adapt("order", "r");
        assertEquals("r", result.templateName());
    }

    @Test
    public void testAdaptReturnsProvidedDataWithBasePackage() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));
        ProvidedAdapter adapter = new ProvidedAdapter(registry);
        ProvidedData result = adapter.adapt("order", "baseEntity");
        assertEquals("com.example", result.basePackage());
    }

    @Test
    public void testAdaptPreservesTemplateNameForBaseEntity() {
        AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.flowaid"));
        ProvidedAdapter adapter = new ProvidedAdapter(registry);
        ProvidedData result = adapter.adapt("order", "baseEntity");
        assertEquals("baseEntity", result.templateName());
        assertEquals("com.flowaid", result.basePackage());
    }
}