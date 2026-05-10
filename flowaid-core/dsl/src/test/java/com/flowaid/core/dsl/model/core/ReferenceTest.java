package com.flowaid.core.dsl.model.core;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class ReferenceTest {

    @Test
    public void testSingleSegment() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals("User", ref.rawText());
        assertEquals(1, ref.pathSegments().size());
        assertEquals("User", ref.pathSegments().get(0));
        assertTrue(ref.isSingleSegment());
        assertFalse(ref.isTwoSegment());
        assertFalse(ref.isThreeSegment());
        assertFalse(ref.isResolved());
    }

    @Test
    public void testTwoSegment() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Reference ref = Reference.twoSegment("order.OrderService", fileMeta, Range.of(1, 1), ServiceFile.class);

        assertEquals("order.OrderService", ref.rawText());
        assertEquals(2, ref.pathSegments().size());
        assertFalse(ref.isSingleSegment());
        assertTrue(ref.isTwoSegment());
        assertFalse(ref.isThreeSegment());
    }

    @Test
    public void testTwoOrThreeSegment_ThreeSegments() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.twoOrThreeSegment("order.service.User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals(3, ref.pathSegments().size());
        assertEquals("order", ref.pathSegments().get(0));
        assertEquals("service", ref.pathSegments().get(1));
        assertEquals("User", ref.pathSegments().get(2));
    }

    @Test
    public void testTwoOrThreeSegment_TwoSegments() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.twoOrThreeSegment("order.User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals(2, ref.pathSegments().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSingleSegment_ThrowsOnDot() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference.single("a.b", fileMeta, Range.of(1, 1), EntityFile.class);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTwoSegment_EndsWithDot() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference.twoSegment("a.", fileMeta, Range.of(1, 1), EntityFile.class);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTwoSegment_WrongSegmentCount() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference.twoSegment("a.b.c", fileMeta, Range.of(1, 1), EntityFile.class);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTwoOrThreeSegment_TooFewSegments() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference.twoOrThreeSegment("a", fileMeta, Range.of(1, 1), EntityFile.class);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTwoOrThreeSegment_TooManySegments() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference.twoOrThreeSegment("a.b.c.d", fileMeta, Range.of(1, 1), EntityFile.class);
    }

    @Test
    public void testResolve() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference<EntityFile> ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), fileMeta);

        ref.resolve(entity);

        assertTrue(ref.isResolved());
        assertEquals(entity, ref.target());
    }

    @Test
    public void testResolveIfAbsent() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference<EntityFile> ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);
        EntityFile entity1 = new EntityFile("User", null, List.of(), Range.of(1, 1), fileMeta);
        EntityFile entity2 = new EntityFile("User", null, List.of(), Range.of(2, 1), fileMeta);

        ref.resolve(entity1);
        ref.resolveIfAbsent(entity2);

        assertEquals(entity1, ref.target());
    }

    @Test
    public void testResolveIfAbsent_NotResolved() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference<EntityFile> ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), fileMeta);

        ref.resolveIfAbsent(entity);

        assertEquals(entity, ref.target());
    }

    @Test
    public void testGetSingleSegment() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals("User", ref.getSingleSegment());
    }

    @Test
    public void testGetSingleSegment_MultipleSegments() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.twoSegment("order.User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertNull(ref.getSingleSegment());
    }

    @Test
    public void testGetTwoSegmentPath() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.twoSegment("order.User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals("order.User", ref.getTwoSegmentPath());
    }

    @Test
    public void testGetTwoSegmentPath_SingleSegment() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertNull(ref.getTwoSegmentPath());
    }

    @Test
    public void testGetFullPath() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.twoSegment("order.User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals("order.User", ref.getFullPath());
    }

    @Test
    public void testToString_Unresolved() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals("User (unresolved)", ref.toString());
    }

    @Test
    public void testToString_Resolved() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference<EntityFile> ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), fileMeta);
        ref.resolve(entity);

        assertTrue(ref.toString().contains("User ->"));
    }

    @Test
    public void testExpectedType() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference<EntityFile> ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertEquals(EntityFile.class, ref.expectedType());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Reference ref = Reference.single("User", fileMeta, Range.of(1, 1), EntityFile.class);

        assertTrue(ref.children().isEmpty());
    }
}