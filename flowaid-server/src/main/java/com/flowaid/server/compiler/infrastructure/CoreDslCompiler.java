package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.CompilationException;
import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.FlowaidDslProcessor;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.engine.CodeGenerator;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.GenerationPlan;
import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.DiagnosticInfo;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GeneratedFile;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
public class CoreDslCompiler implements CompilerService {

    private final CodeGeneratorFactory generatorFactory;
    private ModuleContext compiledContext;
    private CodeGenerator currentGenerator;
    private String currentBasePackage;

    @Override
    public CompileResult compile(List<String> dslPaths, Map<String, String> fileContents) {
        log.info("Compiling {} DSL files", dslPaths.size());

        java.util.List<FileMeta> allFiles = new java.util.ArrayList<>();
        Map<FileMeta, String> allContents = new HashMap<>();

        for (String path : dslPaths) {
            String moduleName = extractModuleName(path);
            String fileName = path.contains("/") ? path.substring(path.lastIndexOf('/') + 1) : path;
            FileMeta meta = new FileMeta(moduleName, fileName, path);
            allFiles.add(meta);
            allContents.put(meta, fileContents.get(path));
        }

        try {
            ModuleContext context = new FlowaidDslProcessor().process(allFiles, allContents);
            this.compiledContext = context;
            invalidateGenerator();

            List<DiagnosticInfo> diagInfos = convertDiagnostics(context.getDiagnostics());
            List<String> moduleNames = new java.util.ArrayList<>(context.allModules().keySet());

            log.info("Compilation successful, modules: {}", moduleNames);
            return CompileResult.succeeded(moduleNames, diagInfos);
        } catch (CompilationException e) {
            this.compiledContext = null;
            invalidateGenerator();
            List<DiagnosticInfo> diagInfos = new java.util.ArrayList<>(convertDiagnostics(e.getDiagnostics()));

            if (diagInfos.isEmpty()) {
                diagInfos.add(DiagnosticInfo.error(e.getMessage()));
            }

            log.warn("Compilation failed: {}", e.getMessage());
            return CompileResult.failed(diagInfos);
        }
    }

    @Override
    public GenerationPlanResult plan(String basePackage) {
        if (compiledContext == null) {
            log.warn("Plan called without prior successful compilation");
            return GenerationPlanResult.failed(List.of(
                    DiagnosticInfo.error("No compilation result available. Compile first.")
            ));
        }

        try {
            CodeGenerator generator = getOrCreateGenerator(basePackage);

            GenerationPlan plan = generator.plan();
            List<GenerationPlanResult.PlanTask> tasks = plan.tasks().stream()
                    .map(t -> new GenerationPlanResult.PlanTask(
                            t.fileId(),
                            t.fileName(),
                            t.moduleName(),
                            t.type().name(),
                            resolveRelativePath(t)
                    ))
                    .toList();

            log.info("Plan generated, {} tasks", tasks.size());
            return GenerationPlanResult.succeeded(tasks);
        } catch (Exception e) {
            log.error("Plan generation failed: {}", e.getMessage(), e);
            return GenerationPlanResult.failed(List.of(
                    DiagnosticInfo.error("Plan generation failed: " + e.getMessage())
            ));
        }
    }

    @Override
    public GenerateResult generate(String basePackage) {
        if (compiledContext == null) {
            log.warn("Generate called without prior successful compilation");
            return GenerateResult.failed(List.of(
                    DiagnosticInfo.error("No compilation result available. Compile first.")
            ));
        }

        try {
            CodeGenerator generator = getOrCreateGenerator(basePackage);

            GenerationPlan plan = generator.plan();
            List<GeneratedFile> files = new java.util.ArrayList<>();

            for (GenerationPlan.FileTask task : plan.tasks()) {
                byte[] content = generator.generate(task.fileId());
                String relativePath = resolveRelativePath(task);
                files.add(new GeneratedFile(
                        task.fileId(),
                        task.fileName(),
                        task.moduleName(),
                        task.type().name(),
                        content,
                        relativePath
                ));
            }

            log.info("Generation successful, {} files generated", files.size());
            return GenerateResult.succeeded(files);
        } catch (Exception e) {
            log.error("Generation failed: {}", e.getMessage(), e);
            return GenerateResult.failed(List.of(
                    DiagnosticInfo.error("Generation failed: " + e.getMessage())
            ));
        }
    }

    private CodeGenerator getOrCreateGenerator(String basePackage) {
        if (currentGenerator == null || !basePackage.equals(currentBasePackage)) {
            this.currentBasePackage = basePackage;
            this.currentGenerator = generatorFactory.create(
                    compiledContext, new GenerationConfig(basePackage));
        }
        return currentGenerator;
    }

    private void invalidateGenerator() {
        this.currentGenerator = null;
        this.currentBasePackage = null;
    }

    private List<DiagnosticInfo> convertDiagnostics(List<Diagnostic> diagnostics) {
        return diagnostics.stream()
                .map(d -> new DiagnosticInfo(
                        d.kind().name(),
                        d.message(),
                        d.fileMeta() != null ? d.fileMeta().relativePath() : "",
                        d.range() != null ? d.range().line() : 0,
                        d.range() != null ? d.range().column() : 0
                ))
                .toList();
    }

    private String extractModuleName(String path) {
        if (path.contains("/modules/")) {
            int start = path.indexOf("/modules/") + "/modules/".length();
            int end = path.indexOf("/", start);
            return end > start ? path.substring(start, end) : path.substring(start);
        }
        String name = path.contains("/") ? path.substring(path.lastIndexOf('/') + 1) : path;
        if (name.contains(".")) {
            name = name.substring(0, name.lastIndexOf('.'));
        }
        return name;
    }

    private String resolveRelativePath(GenerationPlan.FileTask task) {
        String pkg = task.moduleName().toLowerCase();
        String dir = switch (task.type()) {
            case ENTITY, ENUM -> "domain/model";
            case REQUEST, RESPONSE -> "domain/dto";
            case MAPPER -> "infrastructure/mapper";
            case MAPPER_XML -> "resources/mapper";
            case SERVICE -> "application/service";
            case SERVICE_IMPL -> "application/service/impl";
            case CONTROLLER -> "interfaces/controller";
            case UTIL -> "util";
            case COMPONENT -> "domain/component";
            case PROVIDED -> "common";
        };
        return "src/main/java/" + pkg + "/" + dir + "/" + task.fileName();
    }
}