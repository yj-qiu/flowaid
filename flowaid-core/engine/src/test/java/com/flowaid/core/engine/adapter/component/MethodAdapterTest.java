package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class MethodAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private MethodDeclaration createMethod(String name, List<Parameter> params, com.flowaid.core.dsl.model.type.Type returnType) {
        return TestDslFactory.method(name, params, returnType);
    }

    private MethodDeclaration createMethodWithBusiness(String name, List<Parameter> params,
                                                       com.flowaid.core.dsl.model.type.Type returnType, String business) {
        return TestDslFactory.methodWithBusiness(name, params, returnType, business);
    }

    @Test
    public void testAdaptSimpleMethod() {
        MethodDeclaration method = createMethod("getOrder",
                List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                TestDslFactory.entityType("Order"));

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("getOrder", result.name());
        assertEquals("Order", result.returnType().typeName());
        assertEquals(1, result.parameters().size());
        assertNull(result.description());
        assertNull(result.business());
    }

    @Test
    public void testAdaptMethodWithDescription() {
        Description description = new Description("\"Get order by ID\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        MethodDeclaration method = new MethodDeclaration(
                "getOrder",
                List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                TestDslFactory.entityType("Order"),
                description,
                null,
                List.of(),
                TestFileMetas.TEST_RANGE,
                TestFileMetas.TEST_META
        );

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("Get order by ID", result.description());
    }

    @Test
    public void testAdaptMethodWithBusiness() {
        MethodDeclaration method = createMethodWithBusiness(
                "createOrder",
                List.of(TestDslFactory.parameter("request", TestDslFactory.entityType("CreateOrderRequest"))),
                TestDslFactory.entityType("Order"),
                "validate inventory and create order"
        );

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("createOrder", result.name());
        assertEquals("validate inventory and create order", result.business());
    }

    @Test
    public void testAdaptMethodWithVoidReturn() {
        MethodDeclaration method = createMethod("deleteOrder",
                List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                TestDslFactory.voidType());

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("deleteOrder", result.name());
        assertEquals("void", result.returnType().typeName());
        assertNull(result.returnType().importPath());
    }

    @Test
    public void testAdaptMethodWithMultipleParameters() {
        MethodDeclaration method = createMethod(
                "updateStatus",
                List.of(
                        TestDslFactory.parameter("id", TestDslFactory.primitiveType("String")),
                        TestDslFactory.parameter("status", TestDslFactory.enumType("OrderStatus"))
                ),
                TestDslFactory.voidType()
        );

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("updateStatus", result.name());
        assertEquals(2, result.parameters().size());
        assertEquals("id", result.parameters().get(0).name());
        assertEquals("status", result.parameters().get(1).name());
    }

    @Test
    public void testAdaptMethodWithNoParameters() {
        MethodDeclaration method = createMethod("getAll", List.of(), TestDslFactory.listType(TestDslFactory.entityType("Order")));

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("getAll", result.name());
        assertEquals(0, result.parameters().size());
        assertTrue(result.returnType().typeName().startsWith("List"));
    }

    @Test
    public void testAdaptMethodTrimsDescription() {
        Description description = new Description("\"  Get order by ID  \"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        MethodDeclaration method = new MethodDeclaration(
                "getOrder",
                List.of(),
                TestDslFactory.entityType("Order"),
                description,
                null,
                List.of(),
                TestFileMetas.TEST_RANGE,
                TestFileMetas.TEST_META
        );

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("Get order by ID", result.description());
    }

    @Test
    public void testAdaptMethodTrimsBusiness() {
        MethodDeclaration method = TestDslFactory.methodWithBusiness(
                "createOrder",
                List.of(),
                TestDslFactory.entityType("Order"),
                "  validate inventory  "
        );

        MethodAdapter adapter = new MethodAdapter(registry);
        MethodData result = adapter.adapt("order", method);

        assertEquals("validate inventory", result.business());
    }
}