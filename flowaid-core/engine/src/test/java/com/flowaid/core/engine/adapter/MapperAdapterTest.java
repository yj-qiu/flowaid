package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.MapperData;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;

public class MapperAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EntityFile createEntity(String name, List<FieldDeclaration> fields) {
        return new EntityFile(name, null, fields, Range.of(1, 0), Path.of("test.fld"));
    }

    @Test
    public void testAdaptSimpleMapper() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("userId", TestDslFactory.primitiveType("String"))
        ));

        MapperAdapter adapter = new MapperAdapter(registry);
        MapperData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.mapper", result.packageName());
        assertEquals("OrderMapper", result.className());
        assertEquals("com.example.order.mapper.OrderMapper", result.namespace());
        assertNotNull(result.entityType());
        assertEquals("OrderEntity", result.entityType().typeName());
    }

    @Test
    public void testAdaptMapperEntityType() {
        EntityFile entity = createEntity("Order", List.of());

        MapperAdapter adapter = new MapperAdapter(registry);
        MapperData result = adapter.adapt("order", entity);

        assertEquals("OrderEntity", result.entityType().typeName());
        assertEquals("com.example.order.model.OrderEntity", result.entityType().importPath());
    }

    @Test
    public void testAdaptMapperWithFields() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("status", TestDslFactory.enumType("OrderStatus"))
        ));

        MapperAdapter adapter = new MapperAdapter(registry);
        MapperData result = adapter.adapt("order", entity);

        assertEquals(2, result.fields().size());
    }

    @Test
    public void testAdaptMapperImports() {
        EntityFile entity = createEntity("Order", List.of());

        MapperAdapter adapter = new MapperAdapter(registry);
        MapperData result = adapter.adapt("order", entity);

        assertTrue(result.imports().contains("com.example.order.model.OrderEntity"));
    }
}