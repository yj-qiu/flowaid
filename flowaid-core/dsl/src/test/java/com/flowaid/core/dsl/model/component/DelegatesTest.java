package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import org.junit.Test;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class DelegatesTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, com.flowaid.core.dsl.model.definition.ServiceFile.class);
        Reference methodRef = Reference.single("getById", fileMeta, range, MethodDeclaration.class);

        Delegates delegates = new Delegates(serviceRef, methodRef, range, fileMeta);

        assertEquals(serviceRef, delegates.service());
        assertEquals(methodRef, delegates.method());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        Range range = Range.of(1, 1);

        Reference serviceRef = Reference.single("OrderService", fileMeta, range, com.flowaid.core.dsl.model.definition.ServiceFile.class);
        Reference methodRef = Reference.single("getById", fileMeta, range, MethodDeclaration.class);

        Delegates delegates = new Delegates(serviceRef, methodRef, range, fileMeta);

        assertEquals(2, delegates.children().size());
    }
}