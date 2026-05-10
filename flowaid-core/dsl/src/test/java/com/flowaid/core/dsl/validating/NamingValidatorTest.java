package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class NamingValidatorTest {

    private NamingValidator validator;
    private ValidatingContext context;

    @Before
    public void setUp() {
        validator = new NamingValidator();
        context = new ValidatingContext(new com.flowaid.core.dsl.model.context.ModuleContext());
    }

    @Test
    public void testName() {
        assertEquals("NamingValidator", validator.name());
    }

    @Test
    public void testValidateModuleFileName_Matching() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        ModuleFile module = new ModuleFile(
                "order", null,
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.ModuleVisited(module, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateModuleFileName_InconsistentFolder() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "wrongfolder/order.module");
        ModuleFile module = new ModuleFile(
                "order", null,
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.ModuleVisited(module, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("folder name inconsistent"));
    }

    @Test
    public void testValidateServiceFileName() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        ServiceFile service = new ServiceFile(
                "OrderService", null, null,
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.ServiceVisited(service, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateServiceFileName_MissingSuffix() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        ServiceFile service = new ServiceFile(
                "Order", null, null,
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.ServiceVisited(service, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("must end with 'Service'"));
    }

    @Test
    public void testValidateControllerFileName() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        ControllerFile controller = new ControllerFile(
                "OrderController", null, null,
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.ControllerVisited(controller, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateControllerFileName_MissingSuffix() {
        FileMeta fileMeta = new FileMeta("order", "OrderCtrl.fld", "order/OrderCtrl.fld");
        ControllerFile controller = new ControllerFile(
                "OrderCtrl", null, null,
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.ControllerVisited(controller, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("must end with 'Controller'"));
    }

    @Test
    public void testValidateEntityFileName() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        EntityFile entity = new EntityFile(
                "User", null,
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.EntityVisited(entity, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateEnumFileName() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumFile enumFile = new EnumFile(
                "Status",
                java.util.List.of("ACTIVE", "INACTIVE"),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.EnumVisited(enumFile, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidateFileName_Inconsistent() {
        FileMeta fileMeta = new FileMeta("order", "WrongName.fld", "order/WrongName.fld");
        EntityFile entity = new EntityFile(
                "CorrectName", null,
                java.util.Collections.emptyList(),
                Range.of(1, 1), fileMeta
        );

        validator.onEvent(new ValidatingEvent.EntityVisited(entity, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Actual file name inconsistent"));
    }
}