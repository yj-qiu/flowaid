package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class UndeclaredFileValidatorTest {

    private UndeclaredFileValidator validator;
    private ValidatingContext context;

    @Before
    public void setUp() {
        validator = new UndeclaredFileValidator();
        context = new ValidatingContext(new ModuleContext());
    }

    @Test
    public void testName() {
        assertEquals("UndeclaredFileValidator", validator.name());
    }

    @Test
    public void testValidate_ModuleWithNoDeclaredFiles() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        Range range = Range.of(1, 1);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                range, fileMeta
        );

        validator.onEvent(new ValidatingEvent.ModuleVisited(module, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }
}