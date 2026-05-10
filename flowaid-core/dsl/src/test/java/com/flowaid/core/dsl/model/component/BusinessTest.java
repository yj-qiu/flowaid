package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;

public class BusinessTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        Business biz = new Business("Process order", range, fileMeta);

        assertEquals("Process order", biz.value());
        assertEquals(range, biz.range());
        assertEquals(fileMeta, biz.fileMeta());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Business biz = new Business("Test", Range.of(1, 1), fileMeta);

        assertTrue(biz.children().isEmpty());
    }

    @Test
    public void testUnquotedValue_WithDoubleQuotes() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Business biz = new Business("\"Validate and process\"", Range.of(1, 1), fileMeta);

        assertEquals("Validate and process", biz.unquotedValue());
    }

    @Test
    public void testUnquotedValue_NoQuotes() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Business biz = new Business("Validate and process", Range.of(1, 1), fileMeta);

        assertEquals("Validate and process", biz.unquotedValue());
    }
}