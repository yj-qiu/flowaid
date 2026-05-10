package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class ModuleFileTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        Range range = Range.of(1, 1);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                range, fileMeta
        );

        assertEquals("order", module.identifier());
        assertNull(module.description());
        assertTrue(module.entities().isEmpty());
        assertTrue(module.services().isEmpty());
    }

    @Test
    public void testWithEntities() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        Range range = Range.of(1, 1);
        EntityFile entity = new EntityFile("User", null, List.of(), range, fileMeta);
        Reference entityRef = Reference.single("User", fileMeta, range, EntityFile.class);
        entityRef.resolve(entity);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(entityRef),
                List.of(),
                List.of(),
                range, fileMeta
        );

        assertEquals(1, module.entities().size());
    }

    @Test
    public void testWithServices() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        Range range = Range.of(1, 1);
        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), range, fileMeta);
        Reference serviceRef = Reference.single("OrderService", fileMeta, range, ServiceFile.class);
        serviceRef.resolve(service);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(serviceRef),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                range, fileMeta
        );

        assertEquals(1, module.services().size());
    }

    @Test
    public void testWithUtils() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        Range range = Range.of(1, 1);
        UtilFile util = new UtilFile("StringUtil", null, null, List.of(), range, fileMeta);
        Reference utilRef = Reference.single("StringUtil", fileMeta, range, UtilFile.class);
        utilRef.resolve(util);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(utilRef),
                List.of(),
                range, fileMeta
        );

        assertEquals(1, module.utils().size());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
        Range range = Range.of(1, 1);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                range, fileMeta
        );

        assertTrue(module.children().isEmpty());
    }
}