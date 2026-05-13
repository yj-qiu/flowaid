package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.engine.CodeGenerator;
import com.flowaid.core.engine.FreeMarkerCodeGenerator;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.renderer.TemplateProvider;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import freemarker.template.Template;

public class FreeMarkerCodeGeneratorFactory implements CodeGeneratorFactory {

    private final TemplateProvider<Template> templateProvider;

    public FreeMarkerCodeGeneratorFactory(TemplateProvider<Template> templateProvider) {
        this.templateProvider = templateProvider;
    }

    @Override
    public CodeGenerator create(ModuleContext context, GenerationConfig config) {
        return new FreeMarkerCodeGenerator(context, templateProvider, config);
    }
}