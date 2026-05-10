package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.RequestData;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.definition.EntityFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class RequestAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EntityFile createEntity(String name, List<FieldDeclaration> fields) {
        return new EntityFile(name, null, fields, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleRequest() {
        EntityFile entity = createEntity("CreateOrderRequest", List.of(
                TestDslFactory.field("userId", TestDslFactory.primitiveType("String")),
                TestDslFactory.field("productId", TestDslFactory.primitiveType("String"))
        ));

        RequestAdapter adapter = new RequestAdapter(registry);
        RequestData result = adapter.adapt("order", entity);

        assertEquals("com.example.order.model.request", result.packageName());
        assertEquals("CreateOrderRequest", result.className());
        assertEquals(2, result.fields().size());
    }

    @Test
    public void testAdaptRequestWithComplexType() {
        EntityFile entity = createEntity("CreateOrderRequest", List.of(
                TestDslFactory.field("items", TestDslFactory.listType(TestDslFactory.entityType("OrderItem")))
        ));

        RequestAdapter adapter = new RequestAdapter(registry);
        RequestData result = adapter.adapt("order", entity);

        assertEquals(1, result.fields().size());
    }

    @Test
    public void testAdaptEmptyRequest() {
        EntityFile entity = createEntity("EmptyRequest", List.of());

        RequestAdapter adapter = new RequestAdapter(registry);
        RequestData result = adapter.adapt("order", entity);

        assertEquals("EmptyRequest", result.className());
        assertEquals(0, result.fields().size());
    }

    @Test
    public void testAdaptRequestImportsFields() {
        EntityFile entity = createEntity("CreateOrderRequest", List.of(
                TestDslFactory.field("user", TestDslFactory.entityType("User"))
        ));

        RequestAdapter adapter = new RequestAdapter(registry);
        RequestData result = adapter.adapt("order", entity);

        assertTrue(result.imports().contains("com.example.order.model.User"));
    }
}