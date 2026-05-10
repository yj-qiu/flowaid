package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.template.EnumData;
import com.flowaid.core.dsl.model.definition.EnumFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class EnumAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private EnumFile createEnum(String name, List<String> values) {
        return new EnumFile(name, values, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleEnum() {
        EnumFile enumFile = createEnum("OrderStatus", List.of("CREATED", "PAID", "SHIPPED", "COMPLETED"));

        EnumAdapter adapter = new EnumAdapter(registry);
        EnumData result = adapter.adapt("order", enumFile);

        assertEquals("com.example.order.model.enums", result.packageName());
        assertEquals("OrderStatus", result.className());
        assertEquals(4, result.values().size());
        assertTrue(result.values().contains("CREATED"));
        assertTrue(result.values().contains("PAID"));
        assertTrue(result.values().contains("SHIPPED"));
        assertTrue(result.values().contains("COMPLETED"));
    }

    @Test
    public void testAdaptEnumWithSingleValue() {
        EnumFile enumFile = createEnum("OrderStatus", List.of("CREATED"));

        EnumAdapter adapter = new EnumAdapter(registry);
        EnumData result = adapter.adapt("order", enumFile);

        assertEquals(1, result.values().size());
        assertEquals("CREATED", result.values().get(0));
    }

    @Test
    public void testAdaptEmptyEnum() {
        EnumFile enumFile = createEnum("EmptyEnum", List.of());

        EnumAdapter adapter = new EnumAdapter(registry);
        EnumData result = adapter.adapt("order", enumFile);

        assertEquals("EmptyEnum", result.className());
        assertEquals(0, result.values().size());
    }

    @Test
    public void testAdaptEnumImports() {
        EnumFile enumFile = createEnum("OrderStatus", List.of("CREATED", "PAID"));

        EnumAdapter adapter = new EnumAdapter(registry);
        EnumData result = adapter.adapt("order", enumFile);

        assertNotNull(result.imports());
        assertTrue(result.imports().isEmpty());
    }
}