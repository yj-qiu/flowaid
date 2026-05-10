package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.component.Path;
import com.flowaid.core.dsl.model.component.PathSegment;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class PathVariableValidatorTest {

    private PathVariableValidator validator;
    private ValidatingContext context;

    @Before
    public void setUp() {
        validator = new PathVariableValidator();
        context = new ValidatingContext(new ModuleContext());
    }

    @Test
    public void testName() {
        assertEquals("PathVariableValidator", validator.name());
    }

    @Test
    public void testValidate_MatchingPathVariables() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");

        PathSegment users = new PathSegment("users", false, Range.of(1, 1), fileMeta);
        PathSegment id = new PathSegment("id", true, Range.of(1, 8), fileMeta);
        Path path = new Path(List.of(users, id), Range.of(1, 1), fileMeta);

        Parameter param = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", null, null, Range.of(2, 1), fileMeta);
        List<Parameter> pathVars = List.of(param);

        validator.onEvent(new ValidatingEvent.PathAnalyzed(path, pathVars, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_MissingPathVariable() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");

        PathSegment users = new PathSegment("users", false, Range.of(1, 1), fileMeta);
        PathSegment id = new PathSegment("id", true, Range.of(1, 8), fileMeta);
        Path path = new Path(List.of(users, id), Range.of(1, 1), fileMeta);

        Parameter wrongParam = new Parameter(ParameterAnnotation.PATH_VARIABLE, "wrongId", null, null, Range.of(2, 1), fileMeta);
        List<Parameter> pathVars = List.of(wrongParam);

        validator.onEvent(new ValidatingEvent.PathAnalyzed(path, pathVars, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("id"));
        assertTrue(context.diagnostics().get(0).message().contains("has no corresponding @PathVariable"));
    }

    @Test
    public void testValidate_NoPathVariables() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");

        PathSegment users = new PathSegment("users", false, Range.of(1, 1), fileMeta);
        Path path = new Path(List.of(users), Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.PathAnalyzed(path, List.of(), context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_NullPath() {
        validator.onEvent(new ValidatingEvent.PathAnalyzed(null, List.of(), context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_MultiplePathVariables_AllMatch() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");

        PathSegment users = new PathSegment("users", false, Range.of(1, 1), fileMeta);
        PathSegment id = new PathSegment("id", true, Range.of(1, 8), fileMeta);
        PathSegment orders = new PathSegment("orders", false, Range.of(1, 13), fileMeta);
        PathSegment orderId = new PathSegment("orderId", true, Range.of(1, 21), fileMeta);
        Path path = new Path(List.of(users, id, orders, orderId), Range.of(1, 1), fileMeta);

        Parameter param1 = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", null, null, Range.of(2, 1), fileMeta);
        Parameter param2 = new Parameter(ParameterAnnotation.PATH_VARIABLE, "orderId", null, null, Range.of(3, 1), fileMeta);
        List<Parameter> pathVars = List.of(param1, param2);

        validator.onEvent(new ValidatingEvent.PathAnalyzed(path, pathVars, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_MultiplePathVariables_OneMissing() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");

        PathSegment users = new PathSegment("users", false, Range.of(1, 1), fileMeta);
        PathSegment id = new PathSegment("id", true, Range.of(1, 8), fileMeta);
        PathSegment orders = new PathSegment("orders", false, Range.of(1, 13), fileMeta);
        PathSegment orderId = new PathSegment("orderId", true, Range.of(1, 21), fileMeta);
        Path path = new Path(List.of(users, id, orders, orderId), Range.of(1, 1), fileMeta);

        Parameter param1 = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", null, null, Range.of(2, 1), fileMeta);
        List<Parameter> pathVars = List.of(param1);

        validator.onEvent(new ValidatingEvent.PathAnalyzed(path, pathVars, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("orderId"));
    }
}