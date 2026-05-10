package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import org.junit.Test;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class CallReferenceTest {

    @Test
    public void testTwoPartConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, com.flowaid.core.dsl.model.definition.ServiceFile.class);
        Reference methodRef = Reference.single("getById", fileMeta, range, MethodDeclaration.class);

        CallReference call = new CallReference(null, serviceRef, methodRef, range, fileMeta);

        assertNull(call.module());
        assertEquals(serviceRef, call.file());
        assertEquals(methodRef, call.method());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, com.flowaid.core.dsl.model.definition.ServiceFile.class);
        Reference methodRef = Reference.single("getById", fileMeta, range, MethodDeclaration.class);

        CallReference call = new CallReference(null, serviceRef, methodRef, range, fileMeta);

        assertEquals(2, call.children().size());
    }

    @Test
    public void testRangeAndFileMeta() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(5, 10);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, com.flowaid.core.dsl.model.definition.ServiceFile.class);
        Reference methodRef = Reference.single("getById", fileMeta, range, MethodDeclaration.class);

        CallReference call = new CallReference(null, serviceRef, methodRef, range, fileMeta);

        assertEquals(range, call.range());
        assertEquals(fileMeta, call.fileMeta());
    }
}