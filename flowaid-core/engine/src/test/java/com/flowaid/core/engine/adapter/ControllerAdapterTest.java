package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.ControllerData;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.PathSegment;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.enumeration.HttpMethod;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class ControllerAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private ControllerFile createController(String name, String basePath, List<EndpointDeclaration> endpoints) {
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                List.of(new PathSegment("api", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)),
                TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
        return new ControllerFile(name, null, path, endpoints, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    private EndpointDeclaration createEndpoint(HttpMethod httpMethod, String pathStr, com.flowaid.core.dsl.model.type.Type returnType) {
        List<PathSegment> segments = new java.util.ArrayList<>();
        for (String segment : pathStr.split("/")) {
            if (!segment.isEmpty()) {
                boolean isVar = segment.startsWith(":");
                segments.add(new PathSegment(isVar ? segment.substring(1) : segment, isVar, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META));
            }
        }
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                segments, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
        return new EndpointDeclaration(httpMethod, path, List.of(), returnType, null, null, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleController() {
        ControllerFile controller = createController("OrderController", "/api", List.of(
                createEndpoint(HttpMethod.GET, "/orders/:id", TestDslFactory.entityType("Order"))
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
        Description description = new Description("\"Order controller\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        ControllerFile controller = new ControllerFile(
                "OrderController",
                description,
                new com.flowaid.core.dsl.model.component.Path(List.of(new PathSegment("api", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)), TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META),
                List.of(),
                TestFileMetas.TEST_RANGE,
                TestFileMetas.TEST_META
        );

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertEquals("Order controller", result.description());
    }

    @Test
    public void testAdaptControllerWithDelegates() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        List<PathSegment> segments = List.of(new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META));
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(segments, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        EndpointDeclaration endpoint = new EndpointDeclaration(
                HttpMethod.GET, path, List.of(), TestDslFactory.entityType("Order"),
                null, delegates, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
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
                createEndpoint(HttpMethod.GET, "/orders/{id}", TestDslFactory.entityType("Order"))
        ));

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertTrue(result.imports().contains("com.example.common.util.R"));
    }

    @Test
    public void testAdaptControllerWithMultipleEndpoints() {
        ControllerFile controller = createController("OrderController", "/api", List.of(
                createEndpoint(HttpMethod.GET, "/orders/:id", TestDslFactory.entityType("Order")),
                createEndpoint(HttpMethod.POST, "/orders", TestDslFactory.entityType("Order")),
                createEndpoint(HttpMethod.DELETE, "/orders/:id", TestDslFactory.voidType())
        ));

        ControllerAdapter adapter = new ControllerAdapter(registry);
        ControllerData result = adapter.adapt("order", controller);

        assertEquals(3, result.endpoints().size());
    }
}