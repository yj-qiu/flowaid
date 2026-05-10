package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class PathTest {

    @Test
    public void testStaticSegments() {
        PathSegment seg1 = new PathSegment("users", false, Range.of(1, 1), null);
        PathSegment seg2 = new PathSegment("orders", false, Range.of(1, 7), null);
        Path path = new Path(List.of(seg1, seg2), Range.of(1, 1), null);

        assertEquals(2, path.segments().size());
        assertEquals("users", path.segments().get(0).value());
        assertEquals("orders", path.segments().get(1).value());
    }

    @Test
    public void testVariableSegments() {
        PathSegment id = new PathSegment("id", true, Range.of(1, 1), null);
        PathSegment orderId = new PathSegment("orderId", true, Range.of(1, 5), null);
        Path path = new Path(List.of(id, orderId), Range.of(1, 1), null);

        assertEquals(2, path.segments().size());
        assertTrue(path.segments().get(0).isVariable());
        assertTrue(path.segments().get(1).isVariable());
    }

    @Test
    public void testToString_Simple() {
        PathSegment users = new PathSegment("users", false, Range.of(1, 1), null);
        Path path = new Path(List.of(users), Range.of(1, 1), null);

        assertEquals("/users", path.toString());
    }

    @Test
    public void testToString_WithVariables() {
        PathSegment users = new PathSegment("users", false, Range.of(1, 1), null);
        PathSegment id = new PathSegment("id", true, Range.of(1, 7), null);
        Path path = new Path(List.of(users, id), Range.of(1, 1), null);

        assertEquals("/users/{id}", path.toString());
    }

    @Test
    public void testToString_Complex() {
        PathSegment users = new PathSegment("users", false, Range.of(1, 1), null);
        PathSegment id = new PathSegment("id", true, Range.of(1, 7), null);
        PathSegment orders = new PathSegment("orders", false, Range.of(1, 12), null);
        PathSegment orderId = new PathSegment("orderId", true, Range.of(1, 20), null);
        Path path = new Path(List.of(users, id, orders, orderId), Range.of(1, 1), null);

        assertEquals("/users/{id}/orders/{orderId}", path.toString());
    }

    @Test
    public void testChildren() {
        PathSegment seg = new PathSegment("test", false, Range.of(1, 1), null);
        Path path = new Path(List.of(seg), Range.of(1, 1), null);

        assertEquals(1, path.children().size());
        assertEquals(seg, path.children().get(0));
    }
}