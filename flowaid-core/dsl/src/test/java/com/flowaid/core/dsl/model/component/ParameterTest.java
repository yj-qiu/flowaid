package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import static org.junit.Assert.*;

public class ParameterTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        Parameter param = new Parameter(ParameterAnnotation.PATH_VARIABLE, "id", stringType, null, range, fileMeta);

        assertEquals(ParameterAnnotation.PATH_VARIABLE, param.parameterAnnotation().orElse(null));
        assertEquals("id", param.identifier());
        assertEquals(stringType, param.parameterType());
    }

    @Test
    public void testWithDefaultValue() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Literal defaultVal = new Literal(null, "\"default\"", range, fileMeta);

        Parameter param = new Parameter(null, "name", stringType, defaultVal, range, fileMeta);

        assertEquals("name", param.identifier());
        assertTrue(param.defaultValue().isPresent());
        assertEquals(defaultVal, param.defaultValue().get());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        Parameter param = new Parameter(null, "id", stringType, null, range, fileMeta);

        assertEquals(1, param.children().size());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(5, 10);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        Parameter param = new Parameter(null, "id", stringType, null, range, fileMeta);

        assertEquals(range, param.range());
        assertEquals(fileMeta, param.fileMeta());
    }

    @Test
    public void testNoAnnotation() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        Parameter param = new Parameter(null, "id", stringType, null, range, fileMeta);

        assertFalse(param.parameterAnnotation().isPresent());
    }
}