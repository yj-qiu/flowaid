package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.EndpointData;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.component.PathSegment;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.enumeration.HttpMethod;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class EndpointAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EndpointDeclaration createEndpoint(HttpMethod httpMethod, List<PathSegment> segments,
                                                List<Parameter> params,
                                                com.flowaid.core.dsl.model.type.Type returnType) {
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                segments, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
        return new EndpointDeclaration(
                httpMethod, path, params, returnType, null, null,
                TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
    }

    @Test
    public void testAdaptSimpleEndpoint() {
        EndpointDeclaration endpoint = createEndpoint(
                HttpMethod.GET,
                List.of(new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)),
                List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                TestDslFactory.entityType("Order")
        );

        EndpointAdapter adapter = new EndpointAdapter(registry);
        EndpointData result = adapter.adapt("order", endpoint);

        assertEquals("Get", result.httpMethod());
        assertEquals("/orders", result.path());
        assertEquals("Order", result.returnType().typeName());
        assertEquals(1, result.parameters().size());
        assertNull(result.description());
        assertNull(result.delegates());
    }

    @Test
    public void testAdaptEndpointWithPathVariables() {
        EndpointDeclaration endpoint = createEndpoint(
                HttpMethod.GET,
                List.of(
                        new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META),
                        new PathSegment("id", true, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)
                ),
                List.of(),
                TestDslFactory.entityType("Order")
        );

        EndpointAdapter adapter = new EndpointAdapter(registry);
        EndpointData result = adapter.adapt("order", endpoint);

        assertEquals("Get", result.httpMethod());
        assertEquals("/orders/{id}", result.path());
    }

    @Test
    public void testAdaptEndpointWithDescription() {
        Description description = new Description("\"Get order by ID\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                List.of(new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)),
                TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
        EndpointDeclaration endpoint = new EndpointDeclaration(
                HttpMethod.GET, path, List.of(), TestDslFactory.entityType("Order"),
                description, null, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );

        EndpointAdapter adapter = new EndpointAdapter(registry);
        EndpointData result = adapter.adapt("order", endpoint);

        assertEquals("Get order by ID", result.description());
    }

    @Test
    public void testAdaptEndpointWithDelegates() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                List.of(new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)),
                TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
        EndpointDeclaration endpoint = new EndpointDeclaration(
                HttpMethod.GET, path, List.of(), TestDslFactory.entityType("Order"),
                null, delegates, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );

        EndpointAdapter adapter = new EndpointAdapter(registry);
        EndpointData result = adapter.adapt("order", endpoint);

        assertNotNull(result.delegates());
        assertEquals("OrderService", result.delegates().serviceName());
        assertEquals("getOrder", result.delegates().methodName());
    }

    @Test
    public void testAdaptEndpointWithVoidReturn() {
        EndpointDeclaration endpoint = createEndpoint(
                HttpMethod.DELETE,
                List.of(new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)),
                List.of(TestDslFactory.parameter("id", TestDslFactory.primitiveType("String"))),
                TestDslFactory.voidType()
        );

        EndpointAdapter adapter = new EndpointAdapter(registry);
        EndpointData result = adapter.adapt("order", endpoint);

        assertEquals("void", result.returnType().typeName());
    }

    @Test
    public void testAdaptEndpointTrimsDescription() {
        Description description = new Description("\"  Get order by ID  \"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        com.flowaid.core.dsl.model.component.Path path = new com.flowaid.core.dsl.model.component.Path(
                List.of(new PathSegment("orders", false, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META)),
                TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );
        EndpointDeclaration endpoint = new EndpointDeclaration(
                HttpMethod.GET, path, List.of(), TestDslFactory.entityType("Order"),
                description, null, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META
        );

        EndpointAdapter adapter = new EndpointAdapter(registry);
        EndpointData result = adapter.adapt("order", endpoint);

        assertEquals("Get order by ID", result.description());
    }
}