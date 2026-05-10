package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.component.Path;
import com.flowaid.core.dsl.model.component.PathSegment;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class DelegatesValidatorTest {

    private DelegatesValidator validator;
    private ValidatingContext context;
    private FileMeta fileMeta;

    @Before
    public void setUp() {
        validator = new DelegatesValidator();
        context = new ValidatingContext(new ModuleContext());
        fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
    }

    @Test
    public void testName() {
        assertEquals("DelegatesValidator", validator.name());
    }

    @Test
    public void testValidate_MatchingParams() {
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), fileMeta);

        Parameter endpointParam = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", stringType, null, Range.of(1, 1), fileMeta);
        Parameter methodParam = new Parameter(null, "id", stringType, null, Range.of(1, 1), fileMeta);

        Reference<ServiceFile> serviceRef = Reference.single("OrderService", fileMeta, Range.of(1, 1), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef = Reference.single("getById", fileMeta, Range.of(1, 1), com.flowaid.core.dsl.model.component.MethodDeclaration.class);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), fileMeta);
        com.flowaid.core.dsl.model.component.MethodDeclaration method = new com.flowaid.core.dsl.model.component.MethodDeclaration(
                "getById", List.of(methodParam), stringType, null, null, List.of(), Range.of(1, 1), fileMeta);

        serviceRef.resolve(service);
        methodRef.resolve(method);

        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 1), fileMeta);

        Path path = new Path(List.of(new PathSegment("users", false, Range.of(1, 1), fileMeta)), Range.of(1, 1), fileMeta);
        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(endpointParam), stringType, null, null, Range.of(1, 1), fileMeta);

        context.setCurrentNode(endpoint);

        validator.onEvent(new ValidatingEvent.DelegatesAnalyzed(delegates, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_ParameterCountMismatch() {
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), fileMeta);
        PrimitiveType longType = new PrimitiveType("Long", Range.of(1, 1), fileMeta);

        Parameter endpointParam = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", stringType, null, Range.of(1, 1), fileMeta);
        Parameter methodParam1 = new Parameter(null, "id", stringType, null, Range.of(1, 1), fileMeta);
        Parameter methodParam2 = new Parameter(null, "name", stringType, null, Range.of(1, 1), fileMeta);

        Reference<ServiceFile> serviceRef = Reference.single("OrderService", fileMeta, Range.of(1, 1), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef = Reference.single("getById", fileMeta, Range.of(1, 1), com.flowaid.core.dsl.model.component.MethodDeclaration.class);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), fileMeta);
        com.flowaid.core.dsl.model.component.MethodDeclaration method = new com.flowaid.core.dsl.model.component.MethodDeclaration(
                "getById", List.of(methodParam1, methodParam2), longType, null, null, List.of(), Range.of(1, 1), fileMeta);

        serviceRef.resolve(service);
        methodRef.resolve(method);

        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 1), fileMeta);

        Path path = new Path(List.of(new PathSegment("users", false, Range.of(1, 1), fileMeta)), Range.of(1, 1), fileMeta);
        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(endpointParam), longType, null, null, Range.of(1, 1), fileMeta);

        context.setCurrentNode(endpoint);

        validator.onEvent(new ValidatingEvent.DelegatesAnalyzed(delegates, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("parameter count mismatch"));
    }

    @Test
    public void testValidate_ParameterTypeMismatch() {
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), fileMeta);
        PrimitiveType longType = new PrimitiveType("Long", Range.of(1, 1), fileMeta);

        Parameter endpointParam = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", stringType, null, Range.of(1, 1), fileMeta);
        Parameter methodParam = new Parameter(null, "id", longType, null, Range.of(1, 1), fileMeta);

        Reference<ServiceFile> serviceRef = Reference.single("OrderService", fileMeta, Range.of(1, 1), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef = Reference.single("getById", fileMeta, Range.of(1, 1), com.flowaid.core.dsl.model.component.MethodDeclaration.class);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), fileMeta);
        com.flowaid.core.dsl.model.component.MethodDeclaration method = new com.flowaid.core.dsl.model.component.MethodDeclaration(
                "getById", List.of(methodParam), longType, null, null, List.of(), Range.of(1, 1), fileMeta);

        serviceRef.resolve(service);
        methodRef.resolve(method);

        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 1), fileMeta);

        Path path = new Path(List.of(new PathSegment("users", false, Range.of(1, 1), fileMeta)), Range.of(1, 1), fileMeta);
        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(endpointParam), longType, null, null, Range.of(1, 1), fileMeta);

        context.setCurrentNode(endpoint);

        validator.onEvent(new ValidatingEvent.DelegatesAnalyzed(delegates, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("parameter type mismatch"));
    }

    @Test
    public void testValidate_UnresolvedReferences() {
        Reference<ServiceFile> serviceRef = Reference.single("OrderService", fileMeta, Range.of(1, 1), ServiceFile.class);
        Reference<com.flowaid.core.dsl.model.component.MethodDeclaration> methodRef = Reference.single("getById", fileMeta, Range.of(1, 1), com.flowaid.core.dsl.model.component.MethodDeclaration.class);

        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DelegatesAnalyzed(delegates, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }
}