package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.GenerationException;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.junit.Test;

import java.nio.file.Path;

import static org.junit.Assert.*;

public class CallReferenceDependencyAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdaptServiceReference() {
        Reference<ModuleFile> moduleRef = Reference.single("order", Path.of("test.fld"), Range.of(1, 0), ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("OrderService", Path.of("test.fld"), Range.of(1, 0), FlowaidFile.class);
        Reference<MethodDeclaration> methodRef =
                Reference.single("getOrder", Path.of("test.fld"), Range.of(1, 0), MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

        CallReferenceDependencyAdapter adapter = new CallReferenceDependencyAdapter(registry);
        DependencyData result = adapter.adapt("order", callRef);

        assertEquals("OrderService", result.type().typeName());
        assertEquals("com.example.order.service.OrderService", result.type().importPath());
        assertEquals("orderService", result.variableName());
    }

    @Test
    public void testAdaptComponentReference() {
        Reference<ModuleFile> moduleRef = Reference.single("order", Path.of("test.fld"), Range.of(1, 0), ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("LoggingComponent", Path.of("test.fld"), Range.of(1, 0), FlowaidFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("log", Path.of("test.fld"), Range.of(1, 0), com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

        CallReferenceDependencyAdapter adapter = new CallReferenceDependencyAdapter(registry);
        DependencyData result = adapter.adapt("order", callRef);

        assertEquals("LoggingComponent", result.type().typeName());
        assertEquals("com.example.order.component.LoggingComponent", result.type().importPath());
        assertEquals("loggingComponent", result.variableName());
    }

    @Test
    public void testAdaptThrowsForUnknownType() {
        Reference<ModuleFile> moduleRef = Reference.single("order", Path.of("test.fld"), Range.of(1, 0), ModuleFile.class);
        Reference<FlowaidFile> fileRef = Reference.single("UnknownType", Path.of("test.fld"), Range.of(1, 0), FlowaidFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef =
                Reference.single("method", Path.of("test.fld"), Range.of(1, 0), com.flowaid.core.dsl.model.component.MethodDeclaration.class);
        CallReference callRef = new CallReference(moduleRef, fileRef, methodRef, Range.of(1, 0), Path.of("test.fld"));

        CallReferenceDependencyAdapter adapter = new CallReferenceDependencyAdapter(registry);

        assertThrows(GenerationException.class, () -> adapter.adapt("order", callRef));
    }
}