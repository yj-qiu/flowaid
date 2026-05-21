package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.CompilationException;
import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.engine.CodeGenerator;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.GenerationPlan;
import com.flowaid.server.compiler.domain.model.*;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import com.flowaid.server.compiler.domain.service.CompilerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CoreDslCompiler implements CompilerService {

    private final DslProcessor dslProcessor;
    private final CodeGeneratorFactory codeGeneratorFactory;
    private final GenerationConfig generationConfig;
    private final DslFileScanner dslFileScanner;

    @Override
    public Compilation compile() {
        var files = dslFileScanner.scanModules();
        var contents = dslFileScanner.readContents(files);
        return compile(files, contents);
    }

    @Override
    public Compilation compile(List<FileMeta> files, Map<FileMeta, String> fileContents) {
        Compilation compilation = new Compilation();

        try {
            ModuleContext context = dslProcessor.process(files, fileContents);
            CompileResult result = CompileResult.success(
                    context.allModules().keySet().stream().toList(),
                    context.allServices().keySet().stream().toList(),
                    context.allControllers().keySet().stream().toList(),
                    context.allEntities().keySet().stream().toList(),
                    context.allEnums().keySet().stream().toList(),
                    context.allUtils().keySet().stream().toList(),
                    context.allComponents().keySet().stream().toList(),
                    context.getDiagnostics().stream().map(this::buildDiagnosticInfo).toList()
            );
            compilation.markCompiled(context, result);
        } catch (CompilationException e) {
            log.warn("Compilation failed: {}", e.getMessage());
            List<DiagnosticInfo> diagnostics = e.getDiagnostics().stream()
                    .map(this::buildDiagnosticInfo).collect(Collectors.toList());
            diagnostics.add(DiagnosticInfo.error(e.getMessage(), null, 0, 0));
            compilation.markFailed(diagnostics);
        }

        return compilation;
    }

    @Override
    public Compilation plan(Compilation compilation) {
        CodeGenerator generator = codeGeneratorFactory.create(
                compilation.compiledContext(), generationConfig);
        GenerationPlan plan = generator.plan();
        GenerationPlanResult result = buildGenerationPlanResult(plan);
        compilation.markPlanned(result);
        return compilation;
    }

    @Override
    public Compilation generate(Compilation compilation) {
        Compilation planned = plan(compilation);
        GenerationPlanResult planResult = planned.generationPlanResult();
        CodeGenerator generator = codeGeneratorFactory.create(
                compilation.compiledContext(), generationConfig);
        List<GeneratedFile> files = planResult.tasks().stream()
                .map(task -> generateFile(generator, task))
                .toList();
        compilation.markGenerated(GenerateResult.succeeded(files));
        return compilation;
    }

    @Override
    public Compilation generate(Compilation compilation, String fileId) {
        Compilation planned = plan(compilation);
        GenerationPlanResult planResult = planned.generationPlanResult();
        CodeGenerator generator = codeGeneratorFactory.create(
                compilation.compiledContext(), generationConfig);
        List<GeneratedFile> files = planResult.tasks().stream()
                .filter(task -> fileId.equals(task.fileId()))
                .findFirst()
                .map(task -> generateFile(generator, task))
                .stream().toList();
        compilation.markGenerated(GenerateResult.succeeded(files));
        return compilation;
    }

    private GeneratedFile generateFile(CodeGenerator generator, GenerationPlanResult.PlanTask task) {
        byte[] content = generator.generate(task.fileId());
        return new GeneratedFile(
                task.fileId(),
                task.fileName(),
                task.moduleName(),
                task.type(),
                content,
                task.relativePath()
        );
    }

    private GenerationPlanResult buildGenerationPlanResult(GenerationPlan plan) {
        List<GenerationPlanResult.PlanTask> tasks = plan.tasks().stream()
                .map(this::buildPlanTask)
                .toList();
        return GenerationPlanResult.succeeded(tasks);
    }

    private GenerationPlanResult.PlanTask buildPlanTask(GenerationPlan.FileTask fileTask) {
        return new GenerationPlanResult.PlanTask(
                fileTask.fileId(),
                fileTask.fileName(),
                fileTask.moduleName(),
                fileTask.type().name().toLowerCase(),
                resolveGenerationPath(fileTask)
        );
    }

    private String resolveGenerationPath(GenerationPlan.FileTask fileTask) {
        return "";
    }

    private DiagnosticInfo buildDiagnosticInfo(Diagnostic diagnostic) {
        if (diagnostic == null) {
            return null;
        }

        String message = diagnostic.message();
        String source = diagnostic.fileMeta().relativePath();
        int line = diagnostic.range().line();
        int column = diagnostic.range().column();

        if (diagnostic.isError()) {
            return DiagnosticInfo.error(message, source, line, column);
        } else {
            return DiagnosticInfo.warning(message, source, line, column);
        }
    }
}
