package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;

public class PathSegmentTest {

    @Test
    public void testStaticSegment() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        PathSegment segment = new PathSegment("users", false, Range.of(1, 1), fileMeta);

        assertEquals("users", segment.value());
        assertFalse(segment.isVariable());
        assertTrue(segment.children().isEmpty());
    }

    @Test
    public void testVariableSegment() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        PathSegment segment = new PathSegment("id", true, Range.of(1, 5), fileMeta);

        assertEquals("id", segment.value());
        assertTrue(segment.isVariable());
        assertTrue(segment.children().isEmpty());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(5, 10);
        PathSegment segment = new PathSegment("test", false, range, fileMeta);

        assertEquals(range, segment.range());
        assertEquals(fileMeta, segment.fileMeta());
    }
}