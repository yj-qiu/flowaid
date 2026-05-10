package com.flowaid.core.dsl;

import org.junit.Test;
import static org.junit.Assert.*;

public class FileMetaTest {

    @Test
    public void testConstructor() {
        FileMeta meta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");

        assertEquals("order", meta.moduleName());
        assertEquals("OrderService.fld", meta.fileName());
        assertEquals("order/OrderService.fld", meta.relativePath());
    }

    @Test
    public void testToString() {
        FileMeta meta = new FileMeta("testModule", "TestFile.fld", "testModule/TestFile.fld");

        String result = meta.toString();

        assertTrue(result.contains("testModule"));
        assertTrue(result.contains("TestFile.fld"));
        assertTrue(result.contains("testModule/TestFile.fld"));
    }

    @Test
    public void testEquals() {
        FileMeta meta1 = new FileMeta("m", "f.fld", "m/f.fld");
        FileMeta meta2 = new FileMeta("m", "f.fld", "m/f.fld");
        FileMeta meta3 = new FileMeta("m", "g.fld", "m/g.fld");

        assertEquals(meta1, meta2);
        assertNotEquals(meta1, meta3);
    }

    @Test
    public void testHashCode() {
        FileMeta meta1 = new FileMeta("m", "f.fld", "m/f.fld");
        FileMeta meta2 = new FileMeta("m", "f.fld", "m/f.fld");

        assertEquals(meta1.hashCode(), meta2.hashCode());
    }
}