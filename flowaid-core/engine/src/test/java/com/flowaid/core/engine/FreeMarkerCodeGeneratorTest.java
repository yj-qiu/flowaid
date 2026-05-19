package com.flowaid.core.engine;

import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.FlowaidDslProcessor;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.engine.renderer.FreeMarkerTemplateProvider;
import freemarker.cache.StringTemplateLoader;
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

public class FreeMarkerCodeGeneratorTest {

    private ModuleContext moduleContext;
    private FreeMarkerTemplateProvider templateProvider;
    private GenerationConfig config;

    @Before
    public void setUp() throws Exception {
        Path flowaidDir = Path.of("src/test/resources/.flowaid");
        FileMetas fileMetas = scanFlowaidDir(flowaidDir);

        DslProcessor processor = new FlowaidDslProcessor();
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
        Map<String, String> templates = new HashMap<>();

        templates.put("entity", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.EntityData\" -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        templates.put("enum", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.EnumData\" -->package ${data.packageName};\n\npublic enum ${data.className} {\n}");
        templates.put("service", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.ServiceData\" -->package ${data.packageName};\n\npublic interface ${data.className} {\n}");
        templates.put("serviceImpl", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.ServiceImplData\" -->package ${data.packageName};\n\npublic class ${data.serviceNameImpl} {\n}");
        templates.put("controller", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.ControllerData\" -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        templates.put("util", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.UtilData\" -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        templates.put("request", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.RequestData\" -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        templates.put("response", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.ResponseData\" -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        templates.put("mapper", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.MapperData\" -->package ${data.packageName};\n\npublic interface ${data.className} {\n}");
        templates.put("mapperXml", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.MapperXmlData\" --><mapper namespace=\"${data.namespace}\">\n</mapper>\n");
        templates.put("provided", "<#-- @ftlvariable name=\"data\" type=\"com.flowaid.core.engine.template.ProvidedData\" -->package ${data.basePackage};\n");

        Configuration config = new Configuration(Configuration.VERSION_2_3_33);
        config.setTemplateLoader(new StringTemplateLoader());

        FreeMarkerTemplateProvider provider = new FreeMarkerTemplateProvider();

        for (Map.Entry<String, String> entry : templates.entrySet()) {
            try {
                Template template = new Template(entry.getKey(), entry.getValue(), config);
                provider.provide(entry.getKey(), template);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return provider;
    }

    @Test
    public void testPlanGeneratesTasks() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        assertNotNull(plan);
        assertNotNull(plan.tasks());
    }

    @Test
    public void testPlanContainsEntityTasks() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        boolean hasEntityTask = plan.tasks().stream()
                .anyMatch(t -> t.type() == FileType.ENTITY);

        assertTrue(hasEntityTask);
    }

    @Test
    public void testPlanContainsServiceTasks() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        boolean hasServiceTask = plan.tasks().stream()
                .anyMatch(t -> t.type() == FileType.SERVICE);

        assertTrue(hasServiceTask);
    }

    @Test
    public void testPlanContainsControllerTasks() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        boolean hasControllerTask = plan.tasks().stream()
                .anyMatch(t -> t.type() == FileType.CONTROLLER);

        assertTrue(hasControllerTask);
    }

    @Test
    public void testPlanContainsEnumTasks() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        boolean hasEnumTask = plan.tasks().stream()
                .anyMatch(t -> t.type() == FileType.ENUM);

        assertTrue(hasEnumTask);
    }

    @Test
    public void testPlanCanGroupByModule() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        var grouped = plan.groupByModule();

        assertNotNull(grouped);
        assertFalse(grouped.isEmpty());
    }

    @Test
    public void testPlanCanGroupByType() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        var grouped = plan.groupByType();

        assertNotNull(grouped);
        assertFalse(grouped.isEmpty());
    }

    @Test
    public void testFindByFileId() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        var task = plan.tasks().stream().findFirst().orElse(null);
        assertNotNull(task);

        var found = plan.findByFileId(task.fileId());
        assertTrue(found.isPresent());
        assertEquals(task.fileId(), found.get().fileId());
    }

    @Test
    public void testGenerateReturnsBytes() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);
        GenerationPlan plan = generator.plan();

        var task = plan.tasks().stream()
                .filter(t -> t.type() == FileType.ENUM)
                .findFirst()
                .orElse(null);

        if (task != null) {
            byte[] result = generator.generate(task.fileId());
            assertNotNull(result);
            assertTrue(result.length > 0);
        }
    }

    @Test
    public void testGenerateThrowsForUnknownFileId() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);

        assertThrows(GenerationException.class, () -> generator.generate("unknown:UnknownFile"));
    }

    @Test
    public void testPlanIsCached() {
        FreeMarkerCodeGenerator generator = new FreeMarkerCodeGenerator(moduleContext, templateProvider, config);

        GenerationPlan plan1 = generator.plan();
        GenerationPlan plan2 = generator.plan();

        assertSame(plan1, plan2);
    }
}