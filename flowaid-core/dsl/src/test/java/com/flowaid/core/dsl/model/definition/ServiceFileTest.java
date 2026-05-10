package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class ServiceFileTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), range, fileMeta);

        assertEquals("OrderService", service.identifier());
        assertTrue(service.methods().isEmpty());
    }

    @Test
    public void testWithMethods() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        MethodDeclaration method = new MethodDeclaration("getName", List.of(), stringType, null, null, List.of(), range, fileMeta);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(method), range, fileMeta);

        assertEquals(1, service.methods().size());
        assertEquals("getName", service.methods().get(0).identifier());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), range, fileMeta);

        assertTrue(service.children().isEmpty());
    }
}