package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.engine.renderer.FreeMarkerTemplateProvider;
import com.flowaid.core.engine.renderer.TemplateProvider;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import com.flowaid.server.compiler.domain.service.CompilerService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.List;

@org.springframework.context.annotation.Configuration
@EnableConfigurationProperties(CompilerConfig.class)
@Slf4j
@RequiredArgsConstructor
public class CompilerConfiguration {

    private final CompilerConfig compilerConfig;

    private static final List<String> TEMPLATE_NAMES = List.of(
            "entity", "request", "response", "enum", "mapper", "mapperXml",
            "service", "serviceImpl", "controller", "util", "component"
    );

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

    @Bean
    public CompilerService compilerService(CodeGeneratorFactory codeGeneratorFactory) {
        return new CoreDslCompiler(codeGeneratorFactory);
    }

    private void loadTemplates(FreeMarkerTemplateProvider provider) {
        try {
            Configuration cfg = new Configuration(Configuration.VERSION_2_3_33);
            cfg.setClassLoaderForTemplateLoading(
                    Thread.currentThread().getContextClassLoader(),
                    "/" + compilerConfig.getTemplatePath()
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