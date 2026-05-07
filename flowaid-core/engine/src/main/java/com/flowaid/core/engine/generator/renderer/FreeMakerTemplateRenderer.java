package com.flowaid.core.engine.generator.renderer;

import freemarker.template.Template;

import java.io.StringWriter;
import java.util.Map;

import com.flowaid.core.engine.generator.CodeGenerationException;
import com.flowaid.core.engine.generator.util.StringUtils;

public class FreeMakerTemplateRenderer implements TemplateRenderer {

    private final TemplateProvider<Template> templateProvider;

    public FreeMakerTemplateRenderer(TemplateProvider<Template> templateProvider) {
        this.templateProvider = templateProvider;
    }

    @Override
    public String render(Record data) {
        String templateName = toTemplateId(data.getClass().getSimpleName());
        Template template = templateProvider.get(templateName);

        Map<String, Object> dataModel = Map.of("data", data);

        try (StringWriter writer = new StringWriter()) {
            template.process(dataModel, writer);
            return writer.toString();
        } catch (Exception e) {
            throw new CodeGenerationException("Failed to render template: " + templateName, e);
        }
    }

    private String toTemplateId(String className) {
        return StringUtils.toCamelCase(className.substring(0, className.length() - 4));
    }
}
