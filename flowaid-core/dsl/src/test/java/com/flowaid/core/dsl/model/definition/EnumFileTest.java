package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class EnumFileTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        Range range = Range.of(1, 1);

        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE", "INACTIVE"), range, fileMeta);

        assertEquals("Status", enumFile.identifier());
        assertEquals(2, enumFile.enumBody().size());
        assertEquals("ACTIVE", enumFile.enumBody().get(0));
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        Range range = Range.of(1, 1);

        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE"), range, fileMeta);

        assertTrue(enumFile.children().isEmpty());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        Range range = Range.of(5, 10);

        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE"), range, fileMeta);

        assertEquals(range, enumFile.range());
        assertEquals(fileMeta, enumFile.fileMeta());
    }
}