package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;

public class PrimitiveTypeTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        PrimitiveType type = new PrimitiveType("String", Range.of(1, 1), fileMeta);

        assertEquals("String", type.getTypeName());
    }

    @Test
    public void testGetTypeName() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        PrimitiveType type = new PrimitiveType("Integer", Range.of(1, 1), fileMeta);

        assertEquals("Integer", type.getTypeName());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        PrimitiveType type = new PrimitiveType("String", Range.of(1, 1), fileMeta);

        assertTrue(type.children().isEmpty());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        Range range = Range.of(5, 10);

        PrimitiveType type = new PrimitiveType("String", range, fileMeta);

        assertEquals(range, type.range());
        assertEquals(fileMeta, type.fileMeta());
    }
}