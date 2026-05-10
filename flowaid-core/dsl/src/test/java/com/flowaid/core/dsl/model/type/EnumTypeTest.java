package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class EnumTypeTest {

    @Test
    public void testReferenceConstructor() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType("OrderStatus", Range.of(1, 1), fileMeta);

        assertTrue(type.identifier().isPresent());
        assertEquals("OrderStatus", type.identifier().get());
        assertFalse(type.isInline());
        assertFalse(type.isReference());
        assertFalse(type.isAnonymous());
        assertEquals("OrderStatus", type.getTypeName());
    }

    @Test
    public void testNamedInlineConstructor() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType("Status", List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), fileMeta);

        assertTrue(type.identifier().isPresent());
        assertEquals("Status", type.identifier().get());
        assertTrue(type.isInline());
        assertFalse(type.isReference());
        assertFalse(type.isAnonymous());
        assertEquals(2, type.inlineValues().size());
        assertEquals("ACTIVE", type.inlineValues().get(0));
    }

    @Test
    public void testAnonymousInlineConstructor() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType(List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), fileMeta);

        assertFalse(type.identifier().isPresent());
        assertTrue(type.isInline());
        assertFalse(type.isReference());
        assertTrue(type.isAnonymous());
    }

    @Test
    public void testPromotedIdentifier_SingleIdentifier() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType("OrderStatus", Range.of(1, 1), fileMeta);

        String promoted = type.promotedIdentifier("order");

        assertEquals("order$OrderStatus", promoted);
    }

    @Test
    public void testPromotedIdentifier_NamedInline() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType("Status", List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), fileMeta);

        String promoted = type.promotedIdentifier("order");

        assertEquals("order$Status", promoted);
    }

    @Test
    public void testPromotedIdentifier_AnonymousInline() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType(List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), fileMeta);

        String promoted = type.promotedIdentifier("order");

        assertTrue(promoted.startsWith("order$"));
    }

    @Test
    public void testPromotedIdentifier_SameValuesSameHash() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type1 = new EnumType(List.of("A", "B"), Range.of(1, 1), fileMeta);
        EnumType type2 = new EnumType(List.of("A", "B"), Range.of(1, 1), fileMeta);

        assertEquals(type1.promotedIdentifier("order"), type2.promotedIdentifier("order"));
    }

    @Test
    public void testPromotedIdentifier_DifferentValuesDifferentHash() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type1 = new EnumType(List.of("A", "B"), Range.of(1, 1), fileMeta);
        EnumType type2 = new EnumType(List.of("A", "C"), Range.of(1, 1), fileMeta);

        assertNotEquals(type1.promotedIdentifier("order"), type2.promotedIdentifier("order"));
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType("Status", List.of("ACTIVE"), Range.of(1, 1), fileMeta);

        assertTrue(type.children().isEmpty());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        Range range = Range.of(5, 10);

        EnumType type = new EnumType("Status", List.of("ACTIVE"), range, fileMeta);

        assertEquals(range, type.range());
        assertEquals(fileMeta, type.fileMeta());
    }

    @Test
    public void testGetTypeName_AnonymousEnum() {
        FileMeta fileMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        EnumType type = new EnumType(List.of("ACTIVE"), Range.of(1, 1), fileMeta);

        assertEquals("anonymousEnum", type.getTypeName());
    }
}