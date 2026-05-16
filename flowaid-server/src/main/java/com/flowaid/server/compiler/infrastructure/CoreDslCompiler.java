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
import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// TODO: 以下全部是内存操作，以后考虑持久化
@Slf4j
@RequiredArgsConstructor
@Service
public class CoreDslCompiler implements CompilerService {

    private static final String MODULES_FOLDER = "modules";

    private final FileSystemService fileSystemService;
    private final DslProcessor dslProcessor;
    private final CodeGeneratorFactory codeGeneratorFactory;
    private final GenerationConfig generationConfig;
    private CodeGenerator currentGenerator;
    private ModuleContext compiledContext;
    private boolean lastCompileSucceeded;
    private GenerationPlanResult generationPlan;

    @Override
    public CompileResult compile() {
        // 1. 扫描modules文件夹
        List<FileMeta> allFiles = new ArrayList<>();
        Map<FileMeta, String> fileContentsMap = new HashMap<>();

        try (var moduleStream = fileSystemService.list(MODULES_FOLDER)) {
            moduleStream.filter(item -> item.getType() == ResourceType.DIRECTORY)
                    .flatMap(moduleDir -> {
                        String moduleName = moduleDir.getName();
                        return fileSystemService.walk(moduleDir.getPath())
                                .filter(item -> item.getType() == ResourceType.FILE)
                                .filter(item -> {
                                    String name = item.getName();
                                    return name.endsWith(".fld") || name.endsWith(".module");
                                })
                                .map(file -> new FileMeta(moduleName, file.getName(), file.getPath()));
                    })
                    .forEach(meta -> {
                        allFiles.add(meta);
                        // TODO: 从版本控制模块读取文件内容
                        // fileContentsMap.put(meta, fileSystemService.readFileContent(file.getPath()));
                    });
        }

        // 2. 调用process方法
        try {
            compiledContext = dslProcessor.process(allFiles, fileContentsMap);
            lastCompileSucceeded = true;
            generationPlan = null; // 清空之前的计划
            currentGenerator = null; // 清空之前的生成器
        } catch (CompilationException e) {
            List<DiagnosticInfo> diagnosticInfos = e.getDiagnostics().stream()
                    .map(this::buildDiagnosticInfo).toList();
            lastCompileSucceeded = false;
            return CompileResult.failed(diagnosticInfos);
        }

        // 3. 根据文件类型组织结果
        return CompileResult.success(
                compiledContext.allModules().keySet().stream().toList(),
                compiledContext.allServices().keySet().stream().toList(),
                compiledContext.allControllers().keySet().stream().toList(),
                compiledContext.allEntities().keySet().stream().toList(),
                compiledContext.allEnums().keySet().stream().toList(),
                compiledContext.allUtils().keySet().stream().toList(),
                compiledContext.allComponents().keySet().stream().toList(),
                compiledContext.getDiagnostics().stream().map(this::buildDiagnosticInfo).toList()
        );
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

    @Override
    public GenerationPlanResult plan() {
        if (compiledContext != null && !lastCompileSucceeded && generationPlan != null) {
            // 缓存，在上次编译没有成功（没有改变），并且已经生成过计划的时候直接返回
            return generationPlan;
        }

        // 1. 检查是否已经编译，否则快速失败
        if (compiledContext == null) {
            return GenerationPlanResult.failed("尚未编译");
        }

        // 2. 检查是否已经构造了CodeGenerator，否则重新构造
        if (currentGenerator == null) {
            currentGenerator = codeGeneratorFactory.create(compiledContext, generationConfig);
        }

        // 3. 生成计划并且缓存
        generationPlan = buildGenerationPlanResult(currentGenerator.plan());
        return generationPlan;
    }

    private GenerationPlanResult buildGenerationPlanResult(GenerationPlan plan) {
        return GenerationPlanResult.succeeded(plan.tasks().stream().map(this::buildPlanTask).toList());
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
        return ""; // TODO: 解析输出路径
    }

    @Override
    public GenerateResult generate() {
        // 1. 检查是否编译成功，否则快速失败
        if (compiledContext == null) {
            return GenerateResult.failed("尚未编译");
        }

        // 2. 生成计划
        GenerationPlanResult plan = this.plan();

        // 3. 遍历计划，生成所有文件
        return GenerateResult.succeeded(plan.tasks().stream()
                .map(this::generateFile)
                .toList());
    }

    @Override
    public GenerateResult generate(String fileId) {
        // 1. 检查是否编译成功，否则快速失败
        if (compiledContext == null) {
            return GenerateResult.failed("尚未编译");
        }

        // 2. 生成计划
        GenerationPlanResult plan = this.plan();

        // 3. 根据计划生成单个文件
        return GenerateResult.succeeded(plan.tasks().stream()
                .filter(planTask -> fileId.equals(planTask.fileId()))
                .findFirst()
                .map(this::generateFile)
                .stream().toList());
    }

    private GeneratedFile generateFile(GenerationPlanResult.PlanTask planTask) {
        byte[] content = currentGenerator.generate(planTask.fileId());

        return new GeneratedFile(
                planTask.fileId(),
                planTask.fileName(),
                planTask.moduleName(),
                planTask.type(),
                content,
                planTask.relativePath()
        );
    }
}