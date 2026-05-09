package com.flowaid.core.engine.renderer;

import com.flowaid.core.engine.GenerationException;
import com.flowaid.core.engine.template.EntityData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;
import freemarker.template.Configuration;
import freemarker.template.DefaultObjectWrapper;
import freemarker.template.DefaultObjectWrapperBuilder;
import freemarker.template.Template;
import org.junit.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class FreeMarkerTemplateRendererTest {

    private Template createTemplate(String content) throws IOException {
        Configuration config = new Configuration(Configuration.VERSION_2_3_33);
        config.setTemplateLoader(new freemarker.cache.StringTemplateLoader());
        return config.getTemplate("test");
    }

    @Test
    public void testRenderEntityData() throws Exception {
        Configuration config = new Configuration(Configuration.VERSION_2_3_33);
        config.setTemplateLoader(new freemarker.cache.StringTemplateLoader());

        Template template = new Template("entity", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.EntityData\" -->package ${data.packageName};\n\npublic class ${data.className} {\n}", config);

        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider(Map.of("entity", template));
        FreeMarkerTemplateRenderer renderer = new FreeMarkerTemplateRenderer(provider);

        TypeData stringType = new TypeData("String", "java.lang.String");
        FieldData field = new FieldData("name", stringType, "name", null, null);
        EntityData data = new EntityData("com.example.model", "User", "users", null, List.of(field), List.of("java.lang.String"));

        String result = renderer.render(data);

        assertTrue(result.contains("package com.example.model"));
        assertTrue(result.contains("public class User"));
    }

    @Test
    public void testRenderWithNonExistentTemplate() {
        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();
        FreeMarkerTemplateRenderer renderer = new FreeMarkerTemplateRenderer(provider);

        EntityData data = new EntityData("com.example.model", "User", "users", null, List.of(), List.of());

        assertThrows(GenerationException.class, () -> renderer.render(data));
    }

    @Test
    public void testTemplateIdConversion() throws Exception {
        Configuration config = new Configuration(Configuration.VERSION_2_3_33);
        config.setTemplateLoader(new freemarker.cache.StringTemplateLoader());

        Template template = new Template("service", "Service: ${data.className}", config);

        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider(Map.of("service", template));
        FreeMarkerTemplateRenderer renderer = new FreeMarkerTemplateRenderer(provider);

        com.flowaid.core.engine.template.ServiceData serviceData = new com.flowaid.core.engine.template.ServiceData(
                "com.example.service",
                "OrderService",
                "Order service",
                null,
                null,
                List.of(),
                List.of()
        );

        String result = renderer.render(serviceData);
        assertTrue(result.contains("OrderService"));
    }
}