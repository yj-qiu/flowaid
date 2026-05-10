package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.MapperXmlData;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.definition.EntityFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class MapperXmlAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EntityFile createEntity(String name, List<FieldDeclaration> fields) {
        return new EntityFile(name, null, fields, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleMapperXml() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("userId", TestDslFactory.primitiveType("String"))
        ));

        MapperXmlAdapter adapter = new MapperXmlAdapter(registry);
        MapperXmlData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.mapper.OrderMapper", result.namespace());
        assertNotNull(result.entityType());
        assertEquals("OrderEntity", result.entityType().typeName());
        assertEquals(2, result.fields().size());
    }

    @Test
    public void testAdaptMapperXmlEntityType() {
        EntityFile entity = createEntity("Order", List.of());

        MapperXmlAdapter adapter = new MapperXmlAdapter(registry);
        MapperXmlData result = adapter.adapt("order", entity);

        assertEquals("OrderEntity", result.entityType().typeName());
        assertEquals("com.example.order.model.OrderEntity", result.entityType().importPath());
    }

    @Test
    public void testAdaptMapperXmlNamespace() {
        EntityFile entity = createEntity("User", List.of());

        MapperXmlAdapter adapter = new MapperXmlAdapter(registry);
        MapperXmlData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.mapper.UserMapper", result.namespace());
    }

    @Test
    public void testAdaptMapperXmlWithEnumField() {
        EntityFile entity = createEntity("Order", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("status", TestDslFactory.enumType("OrderStatus"))
        ));

        MapperXmlAdapter adapter = new MapperXmlAdapter(registry);
        MapperXmlData result = adapter.adapt("order", entity);

        assertEquals(2, result.fields().size());
    }

    @Test
    public void testAdaptEmptyMapperXml() {
        EntityFile entity = createEntity("EmptyEntity", List.of());

        MapperXmlAdapter adapter = new MapperXmlAdapter(registry);
        MapperXmlData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.mapper.EmptyEntityMapper", result.namespace());
        assertEquals(0, result.fields().size());
    }
}