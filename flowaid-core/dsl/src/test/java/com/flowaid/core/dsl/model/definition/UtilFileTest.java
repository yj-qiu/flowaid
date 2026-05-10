package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class UtilFileTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "StringUtil.fld", "order/StringUtil.fld");
        Range range = Range.of(1, 1);

        UtilFile util = new UtilFile("StringUtil", null, null, List.of(), range, fileMeta);

        assertEquals("StringUtil", util.identifier());
        assertTrue(util.methods().isEmpty());
    }

    @Test
    public void testWithMethods() {
        FileMeta fileMeta = new FileMeta("order", "StringUtil.fld", "order/StringUtil.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        MethodDeclaration method = new MethodDeclaration("trim", List.of(), stringType, null, null, List.of(), range, fileMeta);

        UtilFile util = new UtilFile("StringUtil", null, null, List.of(method), range, fileMeta);

        assertEquals(1, util.methods().size());
        assertEquals("trim", util.methods().get(0).identifier());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "StringUtil.fld", "order/StringUtil.fld");
        Range range = Range.of(1, 1);

        UtilFile util = new UtilFile("StringUtil", null, null, List.of(), range, fileMeta);

        assertTrue(util.children().isEmpty());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "StringUtil.fld", "order/StringUtil.fld");
        Range range = Range.of(5, 10);

        UtilFile util = new UtilFile("StringUtil", null, null, List.of(), range, fileMeta);

        assertEquals(range, util.range());
        assertEquals(fileMeta, util.fileMeta());
    }
}