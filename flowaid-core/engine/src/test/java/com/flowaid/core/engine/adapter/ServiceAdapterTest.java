package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ServiceData;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class ServiceAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private ServiceFile createService(String name, List<MethodDeclaration> methods) {
        return new ServiceFile(name, null, null, methods, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleService() {
        ServiceFile service = createService("OrderService", List.of(
                TestDslFactory.method("getOrder",
                        List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.entityType("Order"))
        ));

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertEquals("com.example.order.service", result.packageName());
        assertEquals("OrderService", result.className());
        assertEquals(1, result.methods().size());
    }

    @Test
    public void testAdaptServiceWithDescription() {
        Description description = new Description("\"Order core service\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        ServiceFile service = new ServiceFile("OrderService", null, description, List.of(), TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertEquals("Order core service", result.description());
    }

    @Test
    public void testAdaptServiceWithoutDescription() {
        ServiceFile service = createService("OrderService", List.of());

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertNull(result.description());
    }

    @Test
    public void testAdaptServiceExtendsType() {
        ServiceFile service = createService("OrderService", List.of());

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertNotNull(result.extendsType());
        assertEquals("IService<OrderEntity>", result.extendsType().typeName());
        assertEquals("com.baomidou.mybatisplus.extension.service.IService", result.extendsType().importPath());
    }

    @Test
    public void testAdaptServiceEntityType() {
        ServiceFile service = createService("OrderService", List.of());

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertNotNull(result.entityType());
        assertEquals("OrderEntity", result.entityType().typeName());
        assertEquals("com.example.order.model.OrderEntity", result.entityType().importPath());
    }

    @Test
    public void testAdaptServiceImportsMethodTypes() {
        ServiceFile service = createService("OrderService", List.of(
                TestDslFactory.method("create",
                        List.of(TestDslFactory.parameter("request", TestDslFactory.entityType("CreateOrderRequest"))),
                        TestDslFactory.entityType("Order"))
        ));

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertTrue(result.imports().contains("com.example.order.model.request.CreateOrderRequest"));
        assertTrue(result.imports().contains("com.example.order.model.OrderEntity"));
        assertTrue(result.imports().contains("com.example.order.mapper.OrderMapper"));
    }

    @Test
    public void testAdaptServiceWithMultipleMethods() {
        ServiceFile service = createService("OrderService", List.of(
                TestDslFactory.method("getOrder",
                        List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.entityType("Order")),
                TestDslFactory.method("create",
                        List.of(TestDslFactory.parameter("request", TestDslFactory.entityType("CreateOrderRequest"))),
                        TestDslFactory.entityType("Order")),
                TestDslFactory.method("delete",
                        List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.voidType())
        ));

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertEquals(3, result.methods().size());
    }

    @Test
    public void testAdaptEmptyService() {
        ServiceFile service = createService("EmptyService", List.of());

        ServiceAdapter adapter = new ServiceAdapter(registry);
        ServiceData result = adapter.adapt("order", service);

        assertEquals("EmptyService", result.className());
        assertEquals(0, result.methods().size());
    }
}