package com.flowaid.core.engine.renderer;

import freemarker.template.Template;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class FreeMarkerTemplateProviderTest {

    @Test
    public void testProvideAndGet() throws Exception {
        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();

        Template mockTemplate = new Template("test", "test content", new freemarker.template.Configuration(freemarker.template.Configuration.VERSION_2_3_30));

        provider.provide("entity", mockTemplate);

        Template retrieved = provider.get("entity");
        assertNotNull(retrieved);
    }

    @Test
    public void testProvideWithConstructor() throws Exception {
        Map<String, Template> templates = new HashMap<>();
        Template mockTemplate = new Template("test", "test content", new freemarker.template.Configuration(freemarker.template.Configuration.VERSION_2_3_30));
        templates.put("entity", mockTemplate);

        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider(templates);

        Template retrieved = provider.get("entity");
        assertNotNull(retrieved);
    }

    @Test
    public void testGetThrowsForMissingTemplate() {
        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();

        assertThrows(RuntimeException.class, () -> provider.get("nonexistent"));
    }

    @Test
    public void testProvideOverwritesExisting() throws Exception {
        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();

        Template template1 = new Template("test", "content1", new freemarker.template.Configuration(freemarker.template.Configuration.VERSION_2_3_30));
        Template template2 = new Template("test", "content2", new freemarker.template.Configuration(freemarker.template.Configuration.VERSION_2_3_30));

        provider.provide("entity", template1);
        provider.provide("entity", template2);

        Template retrieved = provider.get("entity");
        assertNotNull(retrieved);
    }
}