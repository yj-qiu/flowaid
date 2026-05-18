package com.flowaid.core.engine.renderer;

import com.flowaid.core.engine.template.ProvidedData;
import freemarker.template.Template;

import java.io.StringWriter;
import java.util.Map;

import com.flowaid.core.engine.GenerationException;
import com.flowaid.core.engine.util.StringUtils;

public class FreeMarkerTemplateRenderer implements TemplateRenderer {

    private final TemplateProvider<Template> templateProvider;

    public FreeMarkerTemplateRenderer(TemplateProvider<Template> templateProvider) {
        this.templateProvider = templateProvider;
    }

    @Override
    public String render(Record data) {
        String templateName;
        if (data instanceof ProvidedData) {
            templateName = ((ProvidedData) data).templateName();
        } else {
            templateName = toTemplateId(data.getClass().getSimpleName());
        }
        Template template = templateProvider.get(templateName);

        Map<String, Object> dataModel = Map.of("data", data);
        
        try (StringWriter writer = new StringWriter()) {
            template.process(dataModel, writer);
            return writer.toString();
        } catch (Exception e) {
            throw new GenerationException("Failed to render template: " + templateName, e);
        }
    }

    private String toTemplateId(String className) {
        return StringUtils.toCamelCase(className.substring(0, className.length() - 4));
    }
}
