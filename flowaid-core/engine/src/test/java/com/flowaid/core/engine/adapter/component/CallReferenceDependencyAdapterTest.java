package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.definition.ComponentFile;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.GenerationException;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.junit.Test;

import static org.junit.Assert.*;

public class CallReferenceDependencyAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdaptServiceReference() {
        Reference<ModuleFile> moduleRef = Reference.single("order", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("OrderService", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, FlowaidFile.class);
        Reference<MethodDeclaration> methodRef =
                Reference.single("getOrder", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        CallReferenceDependencyAdapter adapter = new CallReferenceDependencyAdapter(registry);
        DependencyData result = adapter.adapt("order", callRef);

        assertEquals("OrderService", result.type().typeName());
        assertEquals("com.example.order.service.OrderService", result.type().importPath());
        assertEquals("orderService", result.variableName());
    }

    @Test
    public void testAdaptComponentReference() {
        Reference<ModuleFile> moduleRef = Reference.single("order", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ModuleFile.class);
        // 此处使用不符合规范，为了测试，使用原始类型绕过泛型检查
        Reference fileRef = Reference.single("LoggingComponent", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ComponentFile.class);
        Reference<MethodDeclaration> methodRef =
                Reference.single("log", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        CallReferenceDependencyAdapter adapter = new CallReferenceDependencyAdapter(registry);
        DependencyData result = adapter.adapt("order", callRef);

        assertEquals("LoggingComponent", result.type().typeName());
        assertEquals("com.example.order.component.LoggingComponent", result.type().importPath());
        assertEquals("loggingComponent", result.variableName());
    }

    @Test
    public void testAdaptThrowsForUnknownType() {
        Reference<ModuleFile> moduleRef = Reference.single("order", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("UnknownType", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, FlowaidFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("method", TestFileMetas.TEST_META, TestFileMetas.TEST_RANGE, com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        CallReferenceDependencyAdapter adapter = new CallReferenceDependencyAdapter(registry);

        assertThrows(GenerationException.class, () -> adapter.adapt("order", callRef));
    }
}