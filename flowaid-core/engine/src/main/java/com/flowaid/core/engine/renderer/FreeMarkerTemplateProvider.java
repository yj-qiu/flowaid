package com.flowaid.core.engine.renderer;

import com.flowaid.core.engine.GenerationException;
import freemarker.template.Template;

import java.util.HashMap;
import java.util.Map;

public class FreeMarkerTemplateProvider implements TemplateProvider<Template> {

    private final Map<String, Template> templates = new HashMap<>();

    public FreeMarkerTemplateProvider() {
    }

    public FreeMarkerTemplateProvider(Map<String, Template> templates) {
        this.templates.putAll(templates);
    }

    public void provide(String name, Template template) {
        templates.put(name, template);
    }

    @Override
    public Template get(String name) {
        Template template = templates.get(name);
        if (template == null) {
            throw new GenerationException("Template not found: " + name);
        }
        return template;
    }
}
