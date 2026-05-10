package com.flowaid.core.dsl.model.core;

import org.junit.Test;
import static org.junit.Assert.*;

public class RangeTest {

    @Test
    public void testOf() {
        Range range = Range.of(10, 5);
        assertEquals(10, range.line());
        assertEquals(5, range.column());
    }

    @Test
    public void testToString() {
        Range range = Range.of(5, 10);
        assertEquals("5:10", range.toString());
    }

    @Test
    public void testEquals() {
        Range range1 = Range.of(1, 2);
        Range range2 = Range.of(1, 2);
        Range range3 = Range.of(1, 3);

        assertEquals(range1, range2);
        assertNotEquals(range1, range3);
    }

    @Test
    public void testHashCode() {
        Range range1 = Range.of(1, 2);
        Range range2 = Range.of(1, 2);

        assertEquals(range1.hashCode(), range2.hashCode());
    }
}