package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.EntityData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;

public class EntityAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EntityFile createEntity(String name, List<FieldDeclaration> fields) {
        return new EntityFile(name, null, fields, Range.of(1, 0), Path.of("test.fld"));
    }

    @Test
    public void testAdaptSimpleEntity() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("userId", TestDslFactory.primitiveType("String"))
        ));

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.model", result.packageName());
        assertEquals("Order", result.className());
        assertEquals("order", result.tableName());
        assertEquals(2, result.fields().size());
        assertNotNull(result.imports());
    }

    @Test
    public void testAdaptEntityWithEnumField() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("status", TestDslFactory.enumType("OrderStatus"))
        ));

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        assertEquals("Order", result.className());
        assertEquals(2, result.fields().size());
        assertTrue(result.imports().contains("com.example.order.model.enums.OrderStatus"));
    }

    @Test
    public void testAdaptEntityWithComplexTypeField() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("user", TestDslFactory.entityType("User"))
        ));

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        assertEquals(1, result.fields().size());
        assertEquals("User", result.fields().get(0).type().typeName());
        assertTrue(result.imports().contains("com.example.order.model.User"));
    }

    @Test
    public void testAdaptEntityWithDefaultValue() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.fieldWithDefault("status", TestDslFactory.primitiveType("String"), "pending")
        ));

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        FieldData field = result.fields().get(0);
        assertEquals("pending", field.defaultValue());
    }

    @Test
    public void testAdaptEntityIncludesBaseEntityImport() {
        EntityFile entity = createEntity("Order", List.of());

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        assertTrue(result.imports().contains("com.example.common.model.BaseEntity"));
    }

    @Test
    public void testAdaptEntityTableNameIsSnakeCase() {
        EntityFile entity = createEntity("OrderDetail", List.of());

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        assertEquals("order_detail", result.tableName());
    }

    @Test
    public void testAdaptEmptyEntity() {
        EntityFile entity = createEntity("EmptyEntity", List.of());

        EntityAdapter adapter = new EntityAdapter(registry);
        EntityData result = adapter.adapt("order", entity);

        assertEquals("EmptyEntity", result.className());
        assertEquals(0, result.fields().size());
    }
}