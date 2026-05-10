package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ServiceImplData;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class ServiceImplAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private ServiceFile createService(String name, List<MethodDeclaration> methods) {
        return new ServiceFile(name, null, null, methods, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleServiceImpl() {
        ServiceFile service = createService("OrderService", List.of(
                TestDslFactory.method("getOrder",
                        List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.entityType("Order"))
        ));

        ServiceImplAdapter adapter = new ServiceImplAdapter(registry);
        ServiceImplData result = adapter.adapt("order", service);

        assertEquals("com.example.order.service.impl", result.packageName());
        assertEquals("OrderService", result.serviceName());
        assertEquals("OrderServiceImpl", result.serviceNameImpl());
    }

    @Test
    public void testAdaptServiceImplExtendsType() {
        ServiceFile service = createService("OrderService", List.of());

        ServiceImplAdapter adapter = new ServiceImplAdapter(registry);
        ServiceImplData result = adapter.adapt("order", service);

        assertNotNull(result.extendsType());
        assertEquals("ServiceImpl<OrderMapper, OrderEntity>", result.extendsType().typeName());
        assertEquals("com.baomidou.mybatisplus.extension.service.impl.ServiceImpl", result.extendsType().importPath());
    }

    @Test
    public void testAdaptServiceImplImplementsType() {
        ServiceFile service = createService("OrderService", List.of());

        ServiceImplAdapter adapter = new ServiceImplAdapter(registry);
        ServiceImplData result = adapter.adapt("order", service);

        assertNotNull(result.implementsType());
        assertEquals("OrderService", result.implementsType().typeName());
        assertEquals("com.example.order.service.OrderService", result.implementsType().importPath());
    }

    @Test
    public void testAdaptServiceImplWithDescription() {
        Description description = new Description("\"Order service implementation\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        ServiceFile service = new ServiceFile("OrderService", null, description, List.of(), TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        ServiceImplAdapter adapter = new ServiceImplAdapter(registry);
        ServiceImplData result = adapter.adapt("order", service);

        assertEquals("Order service implementation", result.description());
    }

    @Test
    public void testAdaptServiceImplWithMethodDependencies() {
        Reference<ModuleFile> moduleRef = Reference.single("order", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("InventoryService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, FlowaidFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("checkStock", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        MethodDeclaration method = TestDslFactory.method("create",
                List.of(TestDslFactory.parameter("request", TestDslFactory.entityType("CreateOrderRequest"))),
                TestDslFactory.entityType("Order"));
        MethodDeclaration methodWithCall = new MethodDeclaration(
                method.identifier(),
                method.parameterList(),
                method.returnType(),
                method.description().orElse(null),
                method.business().orElse(null),
                List.of(callRef),
                TestFileMetas.TEST_RANGE,
                TestFileMetas.TEST_META
        );

        ServiceFile service = createService("OrderService", List.of(methodWithCall));

        ServiceImplAdapter adapter = new ServiceImplAdapter(registry);
        ServiceImplData result = adapter.adapt("order", service);

        assertEquals(1, result.dependencies().size());
        assertEquals("InventoryService", result.dependencies().get(0).type().typeName());
    }

    @Test
    public void testAdaptServiceImplImports() {
        ServiceFile service = createService("OrderService", List.of(
                TestDslFactory.method("create",
                        List.of(TestDslFactory.parameter("request", TestDslFactory.entityType("CreateOrderRequest"))),
                        TestDslFactory.entityType("Order"))
        ));

        ServiceImplAdapter adapter = new ServiceImplAdapter(registry);
        ServiceImplData result = adapter.adapt("order", service);

        assertTrue(result.imports().contains("com.example.order.model.request.CreateOrderRequest"));
        assertTrue(result.imports().contains("com.example.order.model.OrderEntity"));
        assertTrue(result.imports().contains("com.example.order.mapper.OrderMapper"));
        assertTrue(result.imports().contains("com.example.order.service.OrderService"));
    }
}