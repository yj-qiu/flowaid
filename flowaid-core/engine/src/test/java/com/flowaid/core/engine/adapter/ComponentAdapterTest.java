package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ComponentData;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ComponentFile;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class ComponentAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private ComponentFile createComponent(String name, List<MethodDeclaration> methods) {
        return new ComponentFile(name, null, null, methods, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleComponent() {
        ComponentFile component = createComponent("LoggingComponent", List.of(
                TestDslFactory.method("log",
                        List.of(TestDslFactory.parameter("message", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.voidType())
        ));

        ComponentAdapter adapter = new ComponentAdapter(registry);
        ComponentData result = adapter.adapt("order", component);

        assertEquals("com.example.order.component", result.packageName());
        assertEquals("LoggingComponent", result.className());
        assertEquals(1, result.methods().size());
    }

    @Test
    public void testAdaptComponentWithDescription() {
        Description description = new Description("\"Logging utility\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        ComponentFile component = new ComponentFile("LoggingComponent", null, description, List.of(), TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        ComponentAdapter adapter = new ComponentAdapter(registry);
        ComponentData result = adapter.adapt("order", component);

        assertEquals("Logging utility", result.description());
    }

    @Test
    public void testAdaptComponentWithMethodDependencies() {
        Reference<ModuleFile> moduleRef = Reference.single("order", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("OrderService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, FlowaidFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("create", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        MethodDeclaration method = TestDslFactory.method("process",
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

        ComponentFile component = createComponent("OrderProcessor", List.of(methodWithCall));

        ComponentAdapter adapter = new ComponentAdapter(registry);
        ComponentData result = adapter.adapt("order", component);

        assertEquals(1, result.dependencies().size());
        assertEquals("OrderService", result.dependencies().get(0).type().typeName());
    }

    @Test
    public void testAdaptComponentImportsMethodTypes() {
        ComponentFile component = createComponent("OrderProcessor", List.of(
                TestDslFactory.method("process",
                        List.of(TestDslFactory.parameter("request", TestDslFactory.entityType("CreateOrderRequest"))),
                        TestDslFactory.entityType("Order"))
        ));

        ComponentAdapter adapter = new ComponentAdapter(registry);
        ComponentData result = adapter.adapt("order", component);

        assertTrue(result.imports().contains("com.example.order.model.request.CreateOrderRequest"));
        assertTrue(result.imports().contains("com.example.order.model.Order"));
    }

    @Test
    public void testAdaptEmptyComponent() {
        ComponentFile component = createComponent("EmptyComponent", List.of());

        ComponentAdapter adapter = new ComponentAdapter(registry);
        ComponentData result = adapter.adapt("order", component);

        assertEquals("EmptyComponent", result.className());
        assertEquals(0, result.methods().size());
        assertEquals(0, result.dependencies().size());
    }
}