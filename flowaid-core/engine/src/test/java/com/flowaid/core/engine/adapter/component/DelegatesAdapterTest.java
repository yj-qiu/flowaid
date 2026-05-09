package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;

import java.nio.file.Path;

import static org.junit.Assert.*;

public class DelegatesAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdapt() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", Path.of("test.fld"), Range.of(1, 0), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", Path.of("test.fld"), Range.of(1, 0), com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

        DelegatesAdapter adapter = new DelegatesAdapter(registry);
        DelegatesData result = adapter.adapt("order", delegates);

        assertEquals("OrderService", result.serviceName());
        assertEquals("getOrder", result.methodName());
        assertNotNull(result.dependency());
        assertEquals("OrderService", result.dependency().type().typeName());
    }

    @Test
    public void testToInvokeExpression() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", Path.of("test.fld"), Range.of(1, 0), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", Path.of("test.fld"), Range.of(1, 0), com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

        DelegatesAdapter adapter = new DelegatesAdapter(registry);
        DelegatesData result = adapter.adapt("order", delegates);

        assertEquals("OrderService.getOrder()", result.toInvokeExpression());
    }
}