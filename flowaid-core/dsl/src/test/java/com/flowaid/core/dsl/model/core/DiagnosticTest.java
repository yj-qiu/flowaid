package com.flowaid.core.dsl.model.core;

import com.flowaid.core.dsl.FileMeta;
import org.junit.Test;
import static org.junit.Assert.*;

public class DiagnosticTest {

    @Test
    public void testErrorFactory() {
        Range range = Range.of(1, 1);
        FileMeta fileMeta = new FileMeta("testModule", "TestFile.fld", "testModule/TestFile.fld");

        Diagnostic diagnostic = Diagnostic.error("Test error message", range, fileMeta);

        assertEquals(DiagnosticKind.ERROR, diagnostic.kind());
        assertEquals("Test error message", diagnostic.message());
        assertEquals(range, diagnostic.range());
        assertEquals(fileMeta, diagnostic.fileMeta());
        assertTrue(diagnostic.isError());
        assertFalse(diagnostic.isWarning());
    }

    @Test
    public void testWarningFactory() {
        Range range = Range.of(5, 10);
        FileMeta fileMeta = new FileMeta("module", "file.fld", "module/file.fld");

        Diagnostic diagnostic = Diagnostic.warning("Test warning message", range, fileMeta);

        assertEquals(DiagnosticKind.WARNING, diagnostic.kind());
        assertEquals("Test warning message", diagnostic.message());
        assertTrue(diagnostic.isWarning());
        assertFalse(diagnostic.isError());
    }

    @Test
    public void testEquals() {
        Range range1 = Range.of(1, 1);
        Range range2 = Range.of(1, 1);
        FileMeta fileMeta1 = new FileMeta("m", "f.fld", "m/f.fld");
        FileMeta fileMeta2 = new FileMeta("m", "f.fld", "m/f.fld");

        Diagnostic diag1 = Diagnostic.error("msg", range1, fileMeta1);
        Diagnostic diag2 = Diagnostic.error("msg", range2, fileMeta2);

        assertEquals(diag1, diag2);
    }
}