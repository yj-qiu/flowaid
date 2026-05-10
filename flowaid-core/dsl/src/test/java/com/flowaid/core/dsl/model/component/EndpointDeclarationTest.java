package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class EndpointDeclarationTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Path path = new Path(List.of(new PathSegment("users", false, range, fileMeta)), range, fileMeta);
        Parameter param = new Parameter(null, "id", stringType, null, range, fileMeta);

        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(param), stringType, null, null, range, fileMeta);

        assertEquals(path, endpoint.path());
        assertEquals(1, endpoint.parameterList().size());
    }

    @Test
    public void testWithDelegates() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Path path = new Path(List.of(new PathSegment("users", false, range, fileMeta)), range, fileMeta);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, ServiceFile.class);
        Reference methodRef = Reference.single("getById", fileMeta, range, MethodDeclaration.class);
        Delegates delegates = new Delegates(serviceRef, methodRef, range, fileMeta);

        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(), stringType, null, delegates, range, fileMeta);

        assertTrue(endpoint.delegates().isPresent());
        assertEquals(delegates, endpoint.delegates().get());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Path path = new Path(List.of(new PathSegment("users", false, range, fileMeta)), range, fileMeta);

        EndpointDeclaration endpoint = new EndpointDeclaration(
                null, path, List.of(), stringType, null, null, range, fileMeta);

        assertEquals(2, endpoint.children().size());
    }
}