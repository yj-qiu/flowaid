package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.TestFileMetas;
import com.flowaid.core.engine.adapter.component.TestDslFactory;
import com.flowaid.core.engine.template.UtilData;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.definition.UtilFile;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class UtilAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    private UtilFile createUtil(String name, List<MethodDeclaration> methods) {
        return new UtilFile(name, null, null, methods, TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
    }

    @Test
    public void testAdaptSimpleUtil() {
        UtilFile util = createUtil("DateUtils", List.of(
                TestDslFactory.method("format",
                        List.of(TestDslFactory.parameter("date", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.primitiveType("String"))
        ));

        UtilAdapter adapter = new UtilAdapter(registry);
        UtilData result = adapter.adapt("order", util);

        assertEquals("com.example.order.util", result.packageName());
        assertEquals("DateUtils", result.className());
        assertEquals(1, result.methods().size());
    }

    @Test
    public void testAdaptUtilWithDescription() {
        Description description = new Description("\"Date utility methods\"", TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);
        UtilFile util = new UtilFile("DateUtils", null, description, List.of(), TestFileMetas.TEST_RANGE, TestFileMetas.TEST_META);

        UtilAdapter adapter = new UtilAdapter(registry);
        UtilData result = adapter.adapt("order", util);

        assertEquals("Date utility methods", result.description());
    }

    @Test
    public void testAdaptUtilWithoutDescription() {
        UtilFile util = createUtil("StringUtils", List.of());

        UtilAdapter adapter = new UtilAdapter(registry);
        UtilData result = adapter.adapt("order", util);

        assertNull(result.description());
    }

    @Test
    public void testAdaptUtilImportsMethodTypes() {
        UtilFile util = createUtil("OrderUtil", List.of(
                TestDslFactory.method("calculate",
                        List.of(TestDslFactory.parameter("amount", TestDslFactory.entityType("Order"))),
                        TestDslFactory.entityType("Order"))
        ));

        UtilAdapter adapter = new UtilAdapter(registry);
        UtilData result = adapter.adapt("order", util);

        assertTrue(result.imports().contains("com.example.order.model.Order"));
    }

    @Test
    public void testAdaptUtilWithMultipleMethods() {
        UtilFile util = createUtil("IdGenerator", List.of(
                TestDslFactory.method("generate",
                        List.of(TestDslFactory.parameter("type", TestDslFactory.primitiveType("String"))),
                        TestDslFactory.primitiveType("String")),
                TestDslFactory.method("generateSnowflake",
                        List.of(),
                        TestDslFactory.primitiveType("Long"))
        ));

        UtilAdapter adapter = new UtilAdapter(registry);
        UtilData result = adapter.adapt("order", util);

        assertEquals(2, result.methods().size());
    }

    @Test
    public void testAdaptEmptyUtil() {
        UtilFile util = createUtil("EmptyUtil", List.of());

        UtilAdapter adapter = new UtilAdapter(registry);
        UtilData result = adapter.adapt("order", util);

        assertEquals("EmptyUtil", result.className());
        assertEquals(0, result.methods().size());
    }
}