package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.component.Path;
import com.flowaid.core.dsl.model.component.PathSegment;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class ControllerFileTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(1, 1);

        ControllerFile controller = new ControllerFile("OrderController", null, null, List.of(), range, fileMeta);

        assertEquals("OrderController", controller.identifier());
        assertTrue(controller.endpoints().isEmpty());
    }

    @Test
    public void testWithEndpoints() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Path path = new Path(List.of(new PathSegment("users", false, range, fileMeta)), range, fileMeta);
        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(), stringType, null, null, range, fileMeta);

        ControllerFile controller = new ControllerFile("OrderController", null, null, List.of(endpoint), range, fileMeta);

        assertEquals(1, controller.endpoints().size());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(1, 1);

        ControllerFile controller = new ControllerFile("OrderController", null, null, List.of(), range, fileMeta);

        assertTrue(controller.children().isEmpty());
    }
}