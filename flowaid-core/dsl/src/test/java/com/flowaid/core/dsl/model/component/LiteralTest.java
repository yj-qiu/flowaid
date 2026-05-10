package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;

public class LiteralTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);

        Literal literal = new Literal(null, "\"hello\"", range, fileMeta);

        assertEquals("\"hello\"", literal.value());
        assertEquals(range, literal.range());
        assertEquals(fileMeta, literal.fileMeta());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);

        Literal literal = new Literal(null, "\"test\"", range, fileMeta);

        assertTrue(literal.children().isEmpty());
    }

    @Test
    public void testUnquotedValue_WithQuotes() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);

        Literal literal = new Literal(null, "\"hello\"", range, fileMeta);

        assertEquals("hello", literal.unquotedValue());
    }

    @Test
    public void testUnquotedValue_WithoutQuotes() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);

        Literal literal = new Literal(null, "42", range, fileMeta);

        assertEquals("42", literal.unquotedValue());
    }
}