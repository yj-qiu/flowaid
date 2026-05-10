package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class DuplicateDefinitionValidatorTest {

    private DuplicateDefinitionValidator validator;
    private ValidatingContext context;

    @Before
    public void setUp() {
        validator = new DuplicateDefinitionValidator();
        context = new ValidatingContext(new ModuleContext());
    }

    @Test
    public void testName() {
        assertEquals("DuplicateDefinitionValidator", validator.name());
    }

    @Test
    public void testValidateEntityFields_NoDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields = new ArrayList<>();
        fields.add(new FieldDeclaration("id", null, null, Range.of(1, 1), fileMeta));
        fields.add(new FieldDeclaration("name", null, null, Range.of(2, 1), fileMeta));
        EntityFile entity = new EntityFile("Order", null, fields, Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.EntityVisited(entity, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateEntityFields_WithDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields = new ArrayList<>();
        fields.add(new FieldDeclaration("id", null, null, Range.of(1, 1), fileMeta));
        fields.add(new FieldDeclaration("id", null, null, Range.of(2, 1), fileMeta));
        EntityFile entity = new EntityFile("Order", null, fields, Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.EntityVisited(entity, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Duplicate field name"));
    }

    @Test
    public void testValidateEnumValues_NoDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.EnumVisited(enumFile, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateEnumValues_WithDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE", "ACTIVE"), Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.EnumVisited(enumFile, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Duplicate enum value"));
    }

    @Test
    public void testValidateParams_NoDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        List<Parameter> params = new ArrayList<>();
        params.add(new Parameter(null, "id", null, null, Range.of(1, 1), fileMeta));
        params.add(new Parameter(null, "name", null, null, Range.of(2, 1), fileMeta));
        MethodDeclaration method = new MethodDeclaration("test", params, null, null, null, List.of(), Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.MethodVisited(method, null, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateParams_WithDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        List<Parameter> params = new ArrayList<>();
        params.add(new Parameter(null, "id", null, null, Range.of(1, 1), fileMeta));
        params.add(new Parameter(null, "id", null, null, Range.of(2, 1), fileMeta));
        MethodDeclaration method = new MethodDeclaration("test", params, null, null, null, List.of(), Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.MethodVisited(method, null, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Duplicate param"));
    }

    @Test
    public void testValidateMethods_NoDuplicate() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        com.flowaid.core.dsl.model.type.Type stringType = new com.flowaid.core.dsl.model.type.PrimitiveType("String", Range.of(1, 1), fileMeta);
        List<Parameter> params1 = List.of(new Parameter(null, "id", stringType, null, Range.of(1, 1), fileMeta));
        List<Parameter> params2 = List.of(new Parameter(null, "name", stringType, null, Range.of(2, 1), fileMeta));
        List<MethodDeclaration> methods = new ArrayList<>();
        methods.add(new MethodDeclaration("method1", params1, null, null, null, List.of(), Range.of(1, 1), fileMeta));
        methods.add(new MethodDeclaration("method2", params2, null, null, null, List.of(), Range.of(2, 1), fileMeta));

        com.flowaid.core.dsl.model.definition.ServiceFile service =
            new com.flowaid.core.dsl.model.definition.ServiceFile("OrderService", null, null, methods, Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.ServiceVisited(service, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }
}