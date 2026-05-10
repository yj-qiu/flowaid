package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;

public class DescriptionTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        Description desc = new Description("Get user by ID", range, fileMeta);

        assertEquals("Get user by ID", desc.value());
        assertEquals(range, desc.range());
        assertEquals(fileMeta, desc.fileMeta());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Description desc = new Description("Test", Range.of(1, 1), fileMeta);

        assertTrue(desc.children().isEmpty());
    }

    @Test
    public void testUnquotedValue_WithDoubleQuotes() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Description desc = new Description("\"Hello World\"", Range.of(1, 1), fileMeta);

        assertEquals("Hello World", desc.unquotedValue());
    }

    @Test
    public void testUnquotedValue_WithSingleQuotes() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Description desc = new Description("'Hello World'", Range.of(1, 1), fileMeta);

        assertEquals("Hello World", desc.unquotedValue());
    }

    @Test
    public void testUnquotedValue_NoQuotes() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Description desc = new Description("Hello World", Range.of(1, 1), fileMeta);

        assertEquals("Hello World", desc.unquotedValue());
    }

    @Test
    public void testUnquotedValue_Empty() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Description desc = new Description("", Range.of(1, 1), fileMeta);

        assertEquals("", desc.unquotedValue());
    }

    @Test
    public void testUnquotedValue_SingleChar() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Description desc = new Description("\"", Range.of(1, 1), fileMeta);

        assertEquals("\"", desc.unquotedValue());
    }
}