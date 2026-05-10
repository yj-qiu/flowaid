package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ValidatingContextTest {

    private static class TestNode extends com.flowaid.core.dsl.model.core.Node {
        TestNode(Range range, FileMeta fileMeta) {
            super(range, fileMeta);
        }

        @Override
        public java.util.List<com.flowaid.core.dsl.model.core.Node> children() {
            return java.util.Collections.emptyList();
        }
    }

    private ModuleContext moduleContext;
    private ValidatingContext validatingContext;
    private FileMeta testFileMeta;

    @Before
    public void setUp() {
        moduleContext = new ModuleContext();
        validatingContext = new ValidatingContext(moduleContext);
        testFileMeta = new FileMeta("testModule", "TestFile.fld", "testModule/TestFile.fld");
    }

    @Test
    public void testModuleContext() {
        assertEquals(moduleContext, validatingContext.moduleContext());
    }

    @Test
    public void testCurrentNode() {
        assertNull(validatingContext.currentNode());

        TestNode node = new TestNode(Range.of(1, 1), testFileMeta);

        validatingContext.setCurrentNode(node);
        assertEquals(node, validatingContext.currentNode());
    }

    @Test
    public void testCurrentModule() {
        assertNull(validatingContext.currentModule());

        validatingContext.setCurrentModule("order");
        assertEquals("order", validatingContext.currentModule());
    }

    @Test
    public void testAddError() {
        Range range = Range.of(1, 1);

        validatingContext.addError("Test error", range, testFileMeta);

        assertEquals(1, validatingContext.diagnostics().size());
        Diagnostic diag = validatingContext.diagnostics().get(0);
        assertTrue(diag.isError());
        assertEquals("Test error", diag.message());
    }

    @Test
    public void testAddWarning() {
        Range range = Range.of(5, 10);

        validatingContext.addWarning("Test warning", range, testFileMeta);

        assertEquals(1, validatingContext.diagnostics().size());
        Diagnostic diag = validatingContext.diagnostics().get(0);
        assertTrue(diag.isWarning());
        assertEquals("Test warning", diag.message());
    }

    @Test
    public void testDiagnostics() {
        Range range = Range.of(1, 1);
        validatingContext.addError("Error 1", range, testFileMeta);
        validatingContext.addWarning("Warning 1", range, testFileMeta);

        var diagnostics = validatingContext.diagnostics();

        assertEquals(2, diagnostics.size());
    }

    @Test
    public void testSharedData() {
        validatingContext.putSharedData("key1", "value1");
        validatingContext.putSharedData("key2", 42);

        assertEquals("value1", validatingContext.getSharedData("key1"));
        assertEquals(Integer.valueOf(42), validatingContext.getSharedData("key2"));
    }

    @Test
    public void testSharedDataWithDefault() {
        assertEquals("default", validatingContext.getSharedDataOrDefault("nonexistent", "default"));
        assertEquals(Integer.valueOf(100), validatingContext.getSharedDataOrDefault("nonexistent", Integer.valueOf(100)));
    }

    @Test
    public void testGetFilename() {
        assertEquals("TestFile.fld", validatingContext.getFilename(testFileMeta));
        assertEquals("unknown", validatingContext.getFilename(null));
    }
}