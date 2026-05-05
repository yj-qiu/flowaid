package com.flowaid.core.engine.generator;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TemplateRenderer {

    private final Configuration configuration;

    public TemplateRenderer() {
        this.configuration = new Configuration(Configuration.VERSION_2_3_32);
        this.configuration.setClassLoaderForTemplateLoading(
            getClass().getClassLoader(),
            "/templates"
        );
        this.configuration.setDefaultEncoding(StandardCharsets.UTF_8.name());
    }

    public String render(String templateName, Map<String, Object> dataModel) {
        try {
            Template template = configuration.getTemplate(templateName);
            StringWriter writer = new StringWriter();
            template.process(dataModel, writer);
            return writer.toString();
        } catch (IOException | TemplateException e) {
            throw new CodeGenerationException("Failed to render template: " + templateName, e);
        }
    }

    public String render(String templateName, Object dataModel) {
        return render(templateName, toMap(dataModel));
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> toMap(Object obj) {
        if (obj == null) {
            return Map.of();
        }

        Map<String, Object> map = new HashMap<>();

        if (obj instanceof Record record) {
            java.lang.reflect.RecordComponent[] components = record.getClass().getRecordComponents();
            for (var component : components) {
                try {
                    Object value = component.getAccessor().invoke(record);
                    map.put(component.getName(), convertValue(value));
                } catch (Exception e) {
                    throw new CodeGenerationException("Failed to access record component: " + component.getName(), e);
                }
            }
        } else if (obj instanceof Map<?, ?> m) {
            for (var entry : m.entrySet()) {
                map.put(String.valueOf(entry.getKey()), convertValue(entry.getValue()));
            }
        }

        return map;
    }

    @SuppressWarnings("unchecked")
    private Object convertValue(Object value) {
        if (value == null) {
            return null;
        }

        if (value instanceof Record record) {
            return toMap(record);
        }

        if (value instanceof List<?> list) {
            return list.stream()
                .map(this::convertValue)
                .toList();
        }

        return value;
    }
}