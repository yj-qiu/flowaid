package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import static org.junit.Assert.*;

public class FieldDeclarationTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        FieldDeclaration field = new FieldDeclaration("name", stringType, null, range, fileMeta);

        assertEquals("name", field.identifier());
        assertEquals(stringType, field.type());
        assertFalse(field.defaultValue().isPresent());
    }

    @Test
    public void testWithDefaultValue() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Literal defaultVal = new Literal(null, "\"default\"", range, fileMeta);

        FieldDeclaration field = new FieldDeclaration("status", stringType, defaultVal, range, fileMeta);

        assertEquals("status", field.identifier());
        assertTrue(field.defaultValue().isPresent());
        assertEquals(defaultVal, field.defaultValue().get());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        FieldDeclaration field = new FieldDeclaration("name", stringType, null, range, fileMeta);

        assertEquals(1, field.children().size());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(5, 10);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        FieldDeclaration field = new FieldDeclaration("name", stringType, null, range, fileMeta);

        assertEquals(range, field.range());
        assertEquals(fileMeta, field.fileMeta());
    }
}