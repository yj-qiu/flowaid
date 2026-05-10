package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class EntityTypeTest {

    @Test
    public void testReferenceType() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        EntityType type = new EntityType("User", Range.of(1, 1), fileMeta);

        assertFalse(type.isInline());
        assertFalse(type.isReference());
        assertFalse(type.isAnonymous());
        assertEquals("User", type.identifier().orElse(null));
        assertEquals("User", type.getTypeName());
    }

    @Test
    public void testNamedInlineType() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields = List.of(
                new FieldDeclaration("name", null, null, Range.of(1, 5), fileMeta)
        );
        EntityType type = new EntityType("UserEntity", fields, Range.of(1, 1), fileMeta);

        assertTrue(type.isInline());
        assertFalse(type.isReference());
        assertFalse(type.isAnonymous());
        assertEquals("UserEntity", type.identifier().orElse(null));
        assertEquals("UserEntity", type.getTypeName());
        assertEquals("order$UserEntity", type.promotedIdentifier("order"));
    }

    @Test
    public void testAnonymousInlineType() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields = List.of(
                new FieldDeclaration("id", null, null, Range.of(1, 5), fileMeta),
                new FieldDeclaration("name", null, null, Range.of(2, 5), fileMeta)
        );
        EntityType type = new EntityType(fields, Range.of(1, 1), fileMeta);

        assertTrue(type.isInline());
        assertFalse(type.isReference());
        assertTrue(type.isAnonymous());
        assertFalse(type.identifier().isPresent());
        String promoted = type.promotedIdentifier("order");
        assertTrue(promoted.startsWith("order$"));
    }

    @Test
    public void testPromotedIdentifier_NamedInline() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        EntityType type = new EntityType("Address", Range.of(1, 1), fileMeta);

        String promoted = type.promotedIdentifier("order");

        assertEquals("order$Address", promoted);
    }

    @Test
    public void testPromotedIdentifier_AnonymousInline() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields = List.of(
                new FieldDeclaration("street", null, null, Range.of(1, 5), fileMeta),
                new FieldDeclaration("city", null, null, Range.of(2, 5), fileMeta)
        );
        EntityType type = new EntityType(fields, Range.of(1, 1), fileMeta);

        String promoted = type.promotedIdentifier("order");

        assertTrue(promoted.startsWith("order$"));
    }

    @Test
    public void testPromotedIdentifier_ConsistentForSameFields() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields1 = List.of(
                new FieldDeclaration("id", null, null, Range.of(1, 5), fileMeta)
        );
        List<FieldDeclaration> fields2 = List.of(
                new FieldDeclaration("id", null, null, Range.of(1, 5), fileMeta)
        );

        EntityType type1 = new EntityType(fields1, Range.of(1, 1), fileMeta);
        EntityType type2 = new EntityType(fields2, Range.of(1, 1), fileMeta);

        String promoted1 = type1.promotedIdentifier("order");
        String promoted2 = type2.promotedIdentifier("order");

        assertEquals(promoted1, promoted2);
    }

    @Test
    public void testPromotedIdentifier_DifferentFieldsProduceDifferentIds() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields1 = List.of(
                new FieldDeclaration("id", null, null, Range.of(1, 5), fileMeta)
        );
        List<FieldDeclaration> fields2 = List.of(
                new FieldDeclaration("name", null, null, Range.of(1, 5), fileMeta)
        );

        EntityType type1 = new EntityType(fields1, Range.of(1, 1), fileMeta);
        EntityType type2 = new EntityType(fields2, Range.of(1, 1), fileMeta);

        String promoted1 = type1.promotedIdentifier("order");
        String promoted2 = type2.promotedIdentifier("order");

        assertNotEquals(promoted1, promoted2);
    }

    @Test
    public void testInlineFields() {
        FileMeta fileMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        List<FieldDeclaration> fields = List.of(
                new FieldDeclaration("field1", null, null, Range.of(1, 5), fileMeta)
        );
        EntityType type = new EntityType(fields, Range.of(1, 1), fileMeta);

        assertEquals(1, type.inlineFields().size());
        assertEquals("field1", type.inlineFields().get(0).identifier());
    }
}