package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ComponentData;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ComponentFile;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;

public class ComponentAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private ComponentFile createComponent(String name, List<MethodDeclaration> methods) {
        return new ComponentFile(name, null, null, methods, Range.of(1, 0), Path.of("test.fld"));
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
        Description description = new Description("\"Logging utility\"", Range.of(1, 0), Path.of("test.fld"));
        ComponentFile component = new ComponentFile("LoggingComponent", null, description, List.of(), Range.of(1, 0), Path.of("test.fld"));

        ComponentAdapter adapter = new ComponentAdapter(registry);
        ComponentData result = adapter.adapt("order", component);

        assertEquals("Logging utility", result.description());
    }

    @Test
    public void testAdaptComponentWithMethodDependencies() {
        Reference<ModuleFile> moduleRef = Reference.single("order", Path.of("test.fld"), Range.of(1, 0), ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("OrderService", Path.of("test.fld"), Range.of(1, 0), FlowaidFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("create", Path.of("test.fld"), Range.of(1, 0), com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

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
                Range.of(1, 0),
                Path.of("test.fld")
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