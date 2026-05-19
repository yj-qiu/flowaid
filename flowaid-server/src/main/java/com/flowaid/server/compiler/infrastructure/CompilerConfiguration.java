package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FlowaidDslProcessor;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.renderer.FreeMarkerTemplateProvider;
import com.flowaid.core.engine.renderer.TemplateProvider;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import com.flowaid.core.engine.GenerationException;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.exception.ResourceException;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.versioning.application.service.VersioningAppService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateExceptionHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@org.springframework.context.annotation.Configuration
@Slf4j
@RequiredArgsConstructor
public class CompilerConfiguration {

    @Value("${flowaid.compiler.base-package}")
    private String basePackage = "com.example";

    private final FileSystemService fileSystemService;
    private final VersioningAppService versioningAppService;

    @Bean
    public DslProcessor dslProcessor() {
        return new FlowaidDslProcessor();
    }

    @Bean
    public GenerationConfig getGenerationConfig() {
        return new GenerationConfig(basePackage);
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
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_33);
        cfg.setDefaultEncoding("UTF-8");
        cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);

        try (var stream = fileSystemService.walk("templates")) {
            stream
                .filter(item -> item.getType() == ResourceType.FILE)
                .filter(item -> item.getName().endsWith(".ftl"))
                .forEach(item -> {
                    String name = item.getName().replace(".ftl", "");
                    byte[] content = versioningAppService.readContent(item.getPath());
                    String source = new String(content, StandardCharsets.UTF_8);
                    Template template;
                    try {
                        template = new Template(name, source, cfg);
                    } catch (IOException e) {
                        throw new GenerationException("Failed to load template: " + name, e);
                    }
                    provider.provide(name, template);
                    log.debug("Loaded template: {} from {}", name, item.getPath());
                });
        } catch (ResourceException e) {
            log.warn("Templates directory not found, skipping template loading: {}", e.getMessage());
        }
    }
}
