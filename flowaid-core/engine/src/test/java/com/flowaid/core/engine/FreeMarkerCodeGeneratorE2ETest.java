package com.flowaid.core.engine;

import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.FlowaidDslProcessor;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.engine.renderer.FreeMarkerTemplateProvider;
import freemarker.template.Configuration;
import freemarker.template.Template;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class FreeMarkerCodeGeneratorE2ETest {

    private ModuleContext moduleContext;
    private FreeMarkerTemplateProvider templateProvider;
    private GenerationConfig config;

    @Before
    public void setUp() throws Exception {
        Path flowaidDir = Path.of("src/test/resources/.flowaid");
        DslProcessor processor = new FlowaidDslProcessor();
        FileMetas fileMetas = scanFlowaidDir(flowaidDir);
        moduleContext = processor.process(fileMetas.allFiles(), fileMetas.fileContents());
        templateProvider = createTemplateProvider();
        config = new GenerationConfig("com.flowaid");
    }

    private record FileMetas(List<FileMeta> allFiles, Map<FileMeta, String> fileContents) {}

    private FileMetas scanFlowaidDir(Path flowaidDir) throws IOException {
        List<FileMeta> allFiles = new java.util.ArrayList<>();
        Map<FileMeta, String> fileContents = new HashMap<>();
        Path modulesDir = flowaidDir.resolve("modules");
        if (!Files.exists(modulesDir)) {
            return new FileMetas(allFiles, fileContents);
        }
        Files.list(modulesDir)
                .filter(Files::isDirectory)
                .forEach(moduleDir -> {
                    String moduleName = moduleDir.getFileName().toString();
                    try {
                        Files.walk(moduleDir)
                                .filter(Files::isRegularFile)
                                .filter(p -> p.toString().endsWith(".fld") || p.toString().endsWith(".module"))
                                .forEach(file -> {
                                    try {
                                        String content = Files.readString(file);
                                        String fileName = file.getFileName().toString();
                                        String relativePath = flowaidDir.relativize(file).toString().replace("\\", "/");
                                        FileMeta meta = new FileMeta(moduleName, fileName, relativePath);
                                        allFiles.add(meta);
                                        fileContents.put(meta, content);
                                    } catch (IOException e) {
                                        throw new RuntimeException("Failed to read file: " + file, e);
                                    }
                                });
                    } catch (IOException e) {
                        throw new RuntimeException("Failed to scan module directory: " + moduleDir, e);
                    }
                });
        return new FileMetas(allFiles, fileContents);
    }

    private FreeMarkerTemplateProvider createTemplateProvider() throws IOException {
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_33);
        cfg.setDirectoryForTemplateLoading(Path.of("src/test/resources/templates").toFile());
        cfg.setDefaultEncoding("UTF-8");

        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();

        Map<String, String> entryTemplates = new HashMap<>();
        entryTemplates.put("entity", "entity.ftl");
        entryTemplates.put("enum", "enum.ftl");
        entryTemplates.put("service", "service.ftl");
        entryTemplates.put("serviceImpl", "serviceImpl.ftl");
        entryTemplates.put("controller", "controller.ftl");
        entryTemplates.put("util", "util.ftl");
        entryTemplates.put("component", "component.ftl");
        entryTemplates.put("request", "request.ftl");
        entryTemplates.put("response", "response.ftl");
        entryTemplates.put("mapper", "mapper.ftl");
        entryTemplates.put("mapperXml", "mapperXml.ftl");
        entryTemplates.put("r", "provided/r.ftl");
        entryTemplates.put("baseEntity", "provided/baseEntity.ftl");

        for (Map.Entry<String, String> entry : entryTemplates.entrySet()) {
            Template template = cfg.getTemplate(entry.getValue());
            provider.provide(entry.getKey(), template);
        }

        return provider;
    }

    @Test
    public void testPlanShouldGenerateProvidedTasksOnlyOnce() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();
        long providedCount = plan.tasks().stream()
                .filter(t -> t.type() == FileType.PROVIDED)
                .count();
        assertEquals(2, providedCount);
    }

    @Test
    public void testProvidedTasksShouldBeUnderCommonModule() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();
        plan.tasks().stream()
                .filter(t -> t.type() == FileType.PROVIDED)
                .forEach(t -> assertEquals("common", t.moduleName()));
    }

    @Test
    public void testProvidedTasksShouldHaveCorrectFileIds() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();
        assertTrue(plan.findByFileId("common:R").isPresent());
        assertTrue(plan.findByFileId("common:BaseEntity").isPresent());
    }

    @Test
    public void testNoPerModuleProvidedTasks() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();
        boolean hasPerModuleProvided = plan.tasks().stream()
                .filter(t -> t.type() == FileType.PROVIDED)
                .anyMatch(t -> !"common".equals(t.moduleName()));
        assertFalse(hasPerModuleProvided);
    }

    @Test
    public void testGenerateRJava() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        byte[] content = generator.generate("common:R");
        String generated = new String(content, java.nio.charset.StandardCharsets.UTF_8);
        assertTrue(generated.contains("package com.flowaid.common.entity;"));
        assertTrue(generated.contains("public class R"));
    }

    @Test
    public void testGenerateBaseEntity() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        byte[] content = generator.generate("common:BaseEntity");
        String generated = new String(content, java.nio.charset.StandardCharsets.UTF_8);
        assertTrue(generated.contains("package com.flowaid.common.entity;"));
        assertTrue(generated.contains("public class BaseEntity"));
    }

    @Test
    public void testGeneratedEntityExtendsBaseEntity() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();
        plan.tasks().stream()
                .filter(t -> t.type() == FileType.ENTITY)
                .findFirst()
                .ifPresent(task -> {
                    byte[] content = generator.generate(task.fileId());
                    String generated = new String(content, java.nio.charset.StandardCharsets.UTF_8);
                    assertTrue(generated.contains("extends BaseEntity"));
                });
    }

    @Test
    public void testAllFileTypesCanGenerate() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();
        for (GenerationPlan.FileTask task : plan.tasks()) {
            byte[] content = generator.generate(task.fileId());
            assertNotNull(content);
            assertTrue(content.length > 0);
        }
    }
}