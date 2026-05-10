package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.Literal;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DefaultValueTypeValidatorTest {

    private DefaultValueTypeValidator validator;
    private ValidatingContext context;

    @Before
    public void setUp() {
        validator = new DefaultValueTypeValidator();
        context = new ValidatingContext(new ModuleContext());
    }

    @Test
    public void testName() {
        assertEquals("DefaultValueTypeValidator", validator.name());
    }

    @Test
    public void testValidate_ValidString() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "\"hello\"", Range.of(1, 1), fileMeta);
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, stringType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_InvalidString() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "hello", Range.of(1, 1), fileMeta);
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, stringType, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("String value must be a quoted literal"));
    }

    @Test
    public void testValidate_ValidLong() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "12345678901234", Range.of(1, 1), fileMeta);
        PrimitiveType longType = new PrimitiveType("Long", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, longType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_InvalidLong() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "not_a_number", Range.of(1, 1), fileMeta);
        PrimitiveType longType = new PrimitiveType("Long", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, longType, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Invalid Long value"));
    }

    @Test
    public void testValidate_ValidInteger() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "42", Range.of(1, 1), fileMeta);
        PrimitiveType intType = new PrimitiveType("Integer", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, intType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_ValidBooleanTrue() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "true", Range.of(1, 1), fileMeta);
        PrimitiveType boolType = new PrimitiveType("Boolean", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, boolType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_ValidBooleanFalse() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "false", Range.of(1, 1), fileMeta);
        PrimitiveType boolType = new PrimitiveType("Boolean", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, boolType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_InvalidBoolean() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "maybe", Range.of(1, 1), fileMeta);
        PrimitiveType boolType = new PrimitiveType("Boolean", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, boolType, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Invalid Boolean value"));
    }

    @Test
    public void testValidate_ValidDouble() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "3.14159", Range.of(1, 1), fileMeta);
        PrimitiveType doubleType = new PrimitiveType("Double", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, doubleType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_InvalidDouble() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "not_a_double", Range.of(1, 1), fileMeta);
        PrimitiveType doubleType = new PrimitiveType("Double", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, doubleType, context), context);

        assertEquals(1, context.diagnostics().size());
    }

    @Test
    public void testValidate_ValidFloat() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "1.5", Range.of(1, 1), fileMeta);
        PrimitiveType floatType = new PrimitiveType("Float", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, floatType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_ValidBigDecimal() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "123.456789", Range.of(1, 1), fileMeta);
        PrimitiveType bdType = new PrimitiveType("BigDecimal", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, bdType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_InvalidBigDecimal() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "not_decimal", Range.of(1, 1), fileMeta);
        PrimitiveType bdType = new PrimitiveType("BigDecimal", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, bdType, context), context);

        assertEquals(1, context.diagnostics().size());
    }

    @Test
    public void testValidate_ValidLocalDate() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "\"2024-01-15\"", Range.of(1, 1), fileMeta);
        PrimitiveType dateType = new PrimitiveType("LocalDate", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, dateType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_InvalidLocalDate() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "\"2024/01/15\"", Range.of(1, 1), fileMeta);
        PrimitiveType dateType = new PrimitiveType("LocalDate", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, dateType, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("Invalid LocalDate value"));
    }

    @Test
    public void testValidate_ValidLocalDateTime() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "\"2024-01-15T10:30:00\"", Range.of(1, 1), fileMeta);
        PrimitiveType dtType = new PrimitiveType("LocalDateTime", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, dtType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_ValidLocalTime() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "\"14:30:00\"", Range.of(1, 1), fileMeta);
        PrimitiveType timeType = new PrimitiveType("LocalTime", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, timeType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_NullLiteral() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(null, stringType, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_NullType() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Literal literal = new Literal(null, "\"test\"", Range.of(1, 1), fileMeta);

        validator.onEvent(new ValidatingEvent.DefaultValueAnalyzed(literal, null, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }
}