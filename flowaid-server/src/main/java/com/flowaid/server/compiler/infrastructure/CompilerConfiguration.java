package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FlowaidDslProcessor;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.renderer.FreeMarkerTemplateProvider;
import com.flowaid.core.engine.renderer.TemplateProvider;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import java.util.List;

@org.springframework.context.annotation.Configuration
@Slf4j
@RequiredArgsConstructor
public class CompilerConfiguration {

    @Value("${flowaid.compiler.base-package}")
    private String basePackage = "com.example";

    @Value("${flowaid.compiler.template-path}")
    private String templatePath = "templates";

    private static final List<String> TEMPLATE_NAMES = List.of(
            "entity", "request", "response", "enum", "mapper", "mapperXml",
            "service", "serviceImpl", "controller", "util", "component"
    );

    @Bean
    public DslProcessor dslProcessor() {
        return new FlowaidDslProcessor();
    }

    @Bean
    public GenerationConfig getGenerationConfig() {
        return new GenerationConfig(basePackage); // TODO: 之后改为动态读取
    }

    @Bean
    public TemplateProvider<Template> templateProvider() {
        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();
        loadTemplates(provider);
        return provider;
    }

    @Bean
    public CodeGeneratorFactory codeGeneratorFactory(TemplateProvider<Template> templateProvider) {
        return new FreeMarkerCodeGeneratorFactory(templateProvider);
    }

    private void loadTemplates(FreeMarkerTemplateProvider provider) {
        try {
            Configuration cfg = new Configuration(Configuration.VERSION_2_3_33);
            cfg.setClassLoaderForTemplateLoading(
                    Thread.currentThread().getContextClassLoader(),
                    "/" + templatePath
            ); // TODO: 修正为从filesystem读取
            cfg.setDefaultEncoding("UTF-8");

            for (String name : TEMPLATE_NAMES) {
                try {
                    Template template = cfg.getTemplate(name + ".ftl");
                    provider.provide(name, template);
                    log.debug("Loaded template: {}.ftl", name);
                } catch (Exception e) {
                    log.warn("Failed to load template {}.ftl: {}", name, e.getMessage());
                }
            }
            log.info("FreeMarker templates loaded successfully");
        } catch (Exception e) {
            log.error("Failed to initialize FreeMarker configuration: {}", e.getMessage(), e);
        }
    }
}