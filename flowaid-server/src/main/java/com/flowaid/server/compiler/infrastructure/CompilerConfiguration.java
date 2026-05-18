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
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import java.util.HashSet;
import java.util.Set;

@org.springframework.context.annotation.Configuration
@Slf4j
@RequiredArgsConstructor
public class CompilerConfiguration {

    @Value("${flowaid.compiler.base-package}")
    private String basePackage = "com.example";

    @Value("${flowaid.compiler.template-path}")
    private String templatePath = "templates";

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

            ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
            Resource[] resources = resolver.getResources("classpath*:/" + templatePath + "/**/*.ftl");
            Set<String> registered = new HashSet<>();
            int loadedCount = 0;

            for (Resource resource : resources) {
                try {
                    String url = resource.getURL().toString();
                    String relativePath = extractRelativePath(url);
                    Template template = cfg.getTemplate(relativePath);

                    String fileName = relativePath.substring(relativePath.lastIndexOf('/') + 1).replace(".ftl", "");
                    if (registered.add(fileName)) {
                        provider.provide(fileName, template);
                        loadedCount++;
                        log.debug("Loaded template: {} ({})", fileName, relativePath);
                    } else {
                        log.debug("Skipped duplicate template: {} ({})", fileName, relativePath);
                    }
                } catch (Exception e) {
                    log.warn("Failed to load template: {}", e.getMessage());
                }
            }
            // 注册核心所需的 "provided" 模板（renderer 通过 toTemplateId("ProvidedData")→"provided" 查找）
            if (!registered.contains("provided")) {
                Template providedTemplate = new Template("provided",
                        "package ${data.basePackage};",
                        cfg);
                provider.provide("provided", providedTemplate);
                loadedCount++;
                log.debug("Loaded built-in template: provided (inline)");
            }

            log.info("FreeMarker templates loaded: {} templates", loadedCount);
        } catch (Exception e) {
            log.error("Failed to initialize FreeMarker configuration: {}", e.getMessage(), e);
        }
    }
}