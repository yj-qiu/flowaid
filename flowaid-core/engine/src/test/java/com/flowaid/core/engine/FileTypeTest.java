package com.flowaid.core.engine;

import org.junit.Test;

import static org.junit.Assert.*;

public class FileTypeTest {

    @Test
    public void testAllFileTypesExist() {
        FileType[] types = FileType.values();
        assertEquals(12, types.length);
    }

    @Test
    public void testFileTypeValues() {
        assertNotNull(FileType.ENTITY);
        assertNotNull(FileType.MAPPER);
        assertNotNull(FileType.MAPPER_XML);
        assertNotNull(FileType.SERVICE);
        assertNotNull(FileType.SERVICE_IMPL);
        assertNotNull(FileType.CONTROLLER);
        assertNotNull(FileType.ENUM);
        assertNotNull(FileType.REQUEST);
        assertNotNull(FileType.RESPONSE);
        assertNotNull(FileType.UTIL);
        assertNotNull(FileType.PROVIDED);
    }

    @Test
    public void testFileTypeFromOrdinal() {
        assertEquals(FileType.ENTITY, FileType.values()[0]);
    }
}