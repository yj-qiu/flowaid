package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ResponseData;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;

public class ResponseAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EntityFile createEntity(String name, List<FieldDeclaration> fields) {
        return new EntityFile(name, null, fields, Range.of(1, 0), Path.of("test.fld"));
    }

    @Test
    public void testAdaptSimpleResponse() {
        EntityFile entity = createEntity("OrderResponse", List.of(
                TestDslFactory.field("id", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("status", TestDslFactory.enumType("OrderStatus"))
        ));

        ResponseAdapter adapter = new ResponseAdapter(registry);
        ResponseData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.model.response", result.packageName());
        assertEquals("OrderResponse", result.className());
        assertEquals(2, result.fields().size());
    }

    @Test
    public void testAdaptResponseWithComplexType() {
        EntityFile entity = createEntity("OrderResponse", List.of(
                TestDslFactory.field("user", TestDslFactory.entityType("User"))
        ));

        ResponseAdapter adapter = new ResponseAdapter(registry);
        ResponseData result = adapter.adapt("order", entity);

        assertEquals(1, result.fields().size());
        assertEquals("User", result.fields().get(0).type().typeName());
    }

    @Test
    public void testAdaptEmptyResponse() {
        EntityFile entity = createEntity("EmptyResponse", List.of());

        ResponseAdapter adapter = new ResponseAdapter(registry);
        ResponseData result = adapter.adapt("order", entity);

        assertEquals("EmptyResponse", result.className());
        assertEquals(0, result.fields().size());
    }

    @Test
    public void testAdaptResponseImportsFields() {
        EntityFile entity = createEntity("OrderResponse", List.of(
                TestDslFactory.field("user", TestDslFactory.entityType("User")),
                TestDslFactory.field("orderItems", TestDslFactory.listType(TestDslFactory.entityType("OrderItem")))
        ));

        ResponseAdapter adapter = new ResponseAdapter(registry);
        ResponseData result = adapter.adapt("order", entity);

        assertTrue(result.imports().contains("com.example.order.model.User"));
        assertTrue(result.imports().contains("lombok.Data"));
    }

    @Test
    public void testAdaptResponseDeduplicatesImports() {
        EntityFile entity = createEntity("OrderResponse", List.of(
                TestDslFactory.field("user1", TestDslFactory.entityType("User")),
                TestDslFactory.field("user2", TestDslFactory.entityType("User"))
        ));

        ResponseAdapter adapter = new ResponseAdapter(registry);
        ResponseData result = adapter.adapt("order", entity);

        long userImportCount = result.imports().stream()
                .filter(i -> i.equals("com.example.order.model.User"))
                .count();
        assertEquals(1, userImportCount);
    }
}