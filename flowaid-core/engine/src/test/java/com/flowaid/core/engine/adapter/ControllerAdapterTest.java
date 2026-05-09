package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ControllerData;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.PathSegment;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;

public class ControllerAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private ControllerFile createController(String name, String basePath, List<EndpointDeclaration> endpoints) {
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                List.of(new PathSegment("api", false, Range.of(1, 0), Path.of("test.fld"))),
                Range.of(1, 0), Path.of("test.fld")
        );
        return new ControllerFile(name, null, path, endpoints, Range.of(1, 0), Path.of("test.fld"));
    }

    private EndpointDeclaration createEndpoint(String httpMethod, String pathStr, com.flowaid.core.dsl.model.type.Type returnType) {
        List<PathSegment> segments = new java.util.ArrayList<>();
        for (String segment : pathStr.split("/")) {
            if (!segment.isEmpty()) {
                boolean isVar = segment.startsWith(":");
                segments.add(new PathSegment(isVar ? segment.substring(1) : segment, isVar, Range.of(1, 0), Path.of("test.fld")));
            }
        }
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                segments, Range.of(1, 0), Path.of("test.fld")
        );
        return new EndpointDeclaration(httpMethod, path, List.of(), returnType, null, null, Range.of(1, 0), Path.of("test.fld"));
    }

    @Test
    public void testAdaptSimpleController() {
        ControllerFile controller = createController("OrderController", "/api", List.of(
                createEndpoint("GET", "/orders/:id", TestDslFactory.entityType("Order"))
        ));

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertEquals("com.example.order.controller", result.packageName());
        assertEquals("OrderController", result.className());
        assertEquals("OrderController", result.identifier());
        assertEquals(1, result.endpoints().size());
    }

    @Test
    public void testAdaptControllerWithBasePath() {
        ControllerFile controller = createController("OrderController", "/api/v1", List.of());

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertNotNull(result.basePath());
    }

    @Test
    public void testAdaptControllerWithDescription() {
        Description description = new Description("\"Order controller\"", Range.of(1, 0), Path.of("test.fld"));
        ControllerFile controller = new ControllerFile(
                "OrderController",
                description,
                new com.flowaid.core.dsl.model.component.Path(List.of(new PathSegment("api", false, Range.of(1, 0), Path.of("test.fld"))), Range.of(1, 0), Path.of("test.fld")),
                List.of(),
                Range.of(1, 0),
                Path.of("test.fld")
        );

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertEquals("Order controller", result.description());
    }

    @Test
    public void testAdaptControllerWithDelegates() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", Path.of("test.fld"), Range.of(1, 0), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", Path.of("test.fld"), Range.of(1, 0), com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

        List<PathSegment> segments = List.of(new PathSegment("orders", false, Range.of(1, 0), Path.of("test.fld")));
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(segments, Range.of(1, 0), Path.of("test.fld"));
        EndpointDeclaration endpoint = new EndpointDeclaration(
                "GET", path, List.of(), TestDslFactory.entityType("Order"),
                null, delegates, Range.of(1, 0), Path.of("test.fld")
        );

        ControllerFile controller = createController("OrderController", "/api", List.of(endpoint));

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertEquals(1, result.dependencies().size());
        assertEquals("OrderService", result.dependencies().get(0).type().typeName());
    }

    @Test
    public void testAdaptControllerImports() {
        ControllerFile controller = createController("OrderController", "/api", List.of(
                createEndpoint("GET", "/orders/{id}", TestDslFactory.entityType("Order"))
        ));

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertTrue(result.imports().contains("com.example.common.util.R"));
    }

    @Test
    public void testAdaptControllerWithMultipleEndpoints() {
        ControllerFile controller = createController("OrderController", "/api", List.of(
                createEndpoint("GET", "/orders/:id", TestDslFactory.entityType("Order")),
                createEndpoint("POST", "/orders", TestDslFactory.entityType("Order")),
                createEndpoint("DELETE", "/orders/:id", TestDslFactory.voidType())
        ));

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertEquals(3, result.endpoints().size());
    }
}