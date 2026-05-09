package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.ParameterData;
import com.flowaid.core.dsl.model.component.Parameter;
import org.junit.Test;

import static org.junit.Assert.*;

public class ParameterAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdaptSimpleParameter() {
        Parameter param = TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"));

        ParameterAdapter adapter = new ParameterAdapter(registry);
        ParameterData result = adapter.adapt("order", param);

        assertEquals("id", result.name());
        assertEquals("String", result.type().typeName());
        assertNull(result.description());
    }

    @Test
    public void testAdaptParameterWithDescription() {
        Parameter param = TestDslFactory.parameter("name", TestDslFactory.primitiveType("String"));

        ParameterAdapter adapter = new ParameterAdapter(registry);
        ParameterData result = adapter.adapt("order", param);

        assertNull(result.description());
    }

    @Test
    public void testAdaptComplexTypeParameter() {
        Parameter param = TestDslFactory.parameter("user", TestDslFactory.entityType("User"));

        ParameterAdapter adapter = new ParameterAdapter(registry);
        ParameterData result = adapter.adapt("order", param);

        assertEquals("user", result.name());
        assertEquals("User", result.type().typeName());
        assertEquals("com.example.order.model.User", result.type().importPath());
    }
}