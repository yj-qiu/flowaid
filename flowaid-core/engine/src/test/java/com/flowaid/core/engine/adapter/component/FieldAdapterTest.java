package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import org.junit.Test;

import static org.junit.Assert.*;

public class FieldAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdaptSimpleField() {
        FieldDeclaration field = TestDslFactory.field("name", TestDslFactory.primitiveType("String"));

        FieldAdapter adapter = new FieldAdapter(registry);
        FieldData result = adapter.adapt("order", field);

        assertEquals("name", result.name());
        assertEquals("String", result.type().typeName());
        assertEquals("name", result.columnName());
        assertNull(result.description());
        assertNull(result.defaultValue());
    }

    @Test
    public void testAdaptFieldWithDefaultValue() {
        FieldDeclaration field = TestDslFactory.fieldWithDefault("status", TestDslFactory.primitiveType("String"), "active");

        FieldAdapter adapter = new FieldAdapter(registry);
        FieldData result = adapter.adapt("order", field);

        assertEquals("status", result.name());
        assertEquals("active", result.defaultValue());
    }

    @Test
    public void testAdaptFieldWithCamelCaseName() {
        FieldDeclaration field = TestDslFactory.field("orderId", TestDslFactory.primitiveType("String"));

        FieldAdapter adapter = new FieldAdapter(registry);
        FieldData result = adapter.adapt("order", field);

        assertEquals("orderId", result.name());
        assertEquals("order_id", result.columnName());
    }

    @Test
    public void testAdaptComplexTypeField() {
        FieldDeclaration field = TestDslFactory.field("user", TestDslFactory.entityType("User"));

        FieldAdapter adapter = new FieldAdapter(registry);
        FieldData result = adapter.adapt("order", field);

        assertEquals("user", result.name());
        assertEquals("User", result.type().typeName());
        assertEquals("com.example.order.model.User", result.type().importPath());
        assertEquals("user", result.columnName());
    }

    @Test
    public void testAdaptEnumTypeField() {
        FieldDeclaration field = TestDslFactory.field("status", TestDslFactory.enumType("OrderStatus"));

        FieldAdapter adapter = new FieldAdapter(registry);
        FieldData result = adapter.adapt("order", field);

        assertEquals("status", result.name());
        assertEquals("OrderStatus", result.type().typeName());
        assertEquals("com.example.order.model.enums.OrderStatus", result.type().importPath());
    }
}