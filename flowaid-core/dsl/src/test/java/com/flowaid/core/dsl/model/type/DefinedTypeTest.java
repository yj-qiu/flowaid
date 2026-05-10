package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;

public class DefinedTypeTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        DefinedType type = new DefinedType("User", Range.of(1, 1), fileMeta);

        assertEquals("User", type.identifier());
        assertEquals("User", type.getTypeName());
        assertNotNull(type.reference());
        assertFalse(type.reference().isResolved());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        DefinedType type = new DefinedType("User", Range.of(1, 1), fileMeta);

        assertTrue(type.children().isEmpty());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(5, 10);

        DefinedType type = new DefinedType("User", range, fileMeta);

        assertEquals(range, type.range());
        assertEquals(fileMeta, type.fileMeta());
    }
}