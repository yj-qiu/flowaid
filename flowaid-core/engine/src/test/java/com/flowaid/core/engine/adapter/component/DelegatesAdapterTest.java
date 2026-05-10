package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import org.junit.Test;

import static org.junit.Assert.*;

public class DelegatesAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdapt() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        DelegatesAdapter adapter = new DelegatesAdapter(registry);
        DelegatesData result = adapter.adapt("order", delegates);

        assertEquals("OrderService", result.serviceName());
        assertEquals("getOrder", result.methodName());
        assertNotNull(result.dependency());
        assertEquals("OrderService", result.dependency().type().typeName());
    }

    @Test
    public void testToInvokeExpression() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("getOrder", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        DelegatesAdapter adapter = new DelegatesAdapter(registry);
        DelegatesData result = adapter.adapt("order", delegates);

        assertEquals("OrderService.getOrder()", result.toInvokeExpression());
    }
}