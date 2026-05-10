package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class MethodDeclarationTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Parameter param = new Parameter(null, "id", stringType, null, range, fileMeta);

        MethodDeclaration method = new MethodDeclaration(
                "getById", List.of(param), stringType, null, null, List.of(), range, fileMeta);

        assertEquals("getById", method.identifier());
        assertEquals(1, method.parameterList().size());
        assertEquals(stringType, method.returnType());
    }

    @Test
    public void testWithDescription() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Description desc = new Description("Get user by ID", range, fileMeta);

        MethodDeclaration method = new MethodDeclaration(
                "getById", List.of(), stringType, desc, null, List.of(), range, fileMeta);

        assertTrue(method.description().isPresent());
        assertEquals("Get user by ID", method.description().get().value());
    }

    @Test
    public void testWithBusiness() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        Business biz = new Business("Business logic here", range, fileMeta);

        MethodDeclaration method = new MethodDeclaration(
                "getById", List.of(), stringType, null, biz, List.of(), range, fileMeta);

        assertTrue(method.business().isPresent());
        assertEquals("Business logic here", method.business().get().value());
    }

    @Test
    public void testWithCallReferences() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, ServiceFile.class);
        Reference methodRef = Reference.single("getName", fileMeta, range, MethodDeclaration.class);
        CallReference call = new CallReference(null, serviceRef, methodRef, range, fileMeta);

        MethodDeclaration method = new MethodDeclaration(
                "getUserName", List.of(), stringType, null, null, List.of(call), range, fileMeta);

        assertEquals(1, method.callReferenceList().size());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);

        MethodDeclaration method = new MethodDeclaration(
                "getName", List.of(), stringType, null, null, List.of(), range, fileMeta);

        assertEquals(1, method.children().size());
    }
}