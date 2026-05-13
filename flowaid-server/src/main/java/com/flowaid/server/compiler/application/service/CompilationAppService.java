package com.flowaid.server.compiler.application.service;

import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.DiagnosticInfo;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GeneratedFile;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.compiler.infrastructure.CompilerConfig;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.ResourceType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompilationAppService {

    private static final String MODULES_DIR = "modules";

    private final CompilerService compilerService;
    private final FileSystemService fileSystemService;
    private final CompilerConfig compilerConfig;

    public CompileResult compile() {
        log.info("Compilation requested for all modules");

        List<String> allFilePaths = scanAllModules();
        log.info("Scanned {} .fld files: {}", allFilePaths.size(), allFilePaths);
        Map<String, String> fileContents = loadFileContents(allFilePaths);

        if (allFilePaths.isEmpty()) {
            return CompileResult.failed(List.of(
                    DiagnosticInfo.error("No .fld files found under modules/")
            ));
        }

        return compilerService.compile(allFilePaths, fileContents);
    }

    public GenerateResult generate() {
        String basePackage = compilerConfig.getBasePackage();
        log.info("Code generation requested with basePackage: {}", basePackage);

        GenerateResult result = compilerService.generate(basePackage);

        if (result.success()) {
            writeGeneratedFiles(result.files());
        }

        return result;
    }

    public GenerateResult compileAndGenerate() {
        log.info("Compile and generate requested");

        CompileResult compileResult = compile();

        if (!compileResult.success()) {
            return GenerateResult.failed(compileResult.diagnostics());
        }

        return generate();
    }

    public GenerationPlanResult plan() {
        String basePackage = compilerConfig.getBasePackage();
        log.info("Plan requested with basePackage: {}", basePackage);

        CompileResult compileResult = compile();

        if (!compileResult.success()) {
            return GenerationPlanResult.failed(compileResult.diagnostics());
        }

        return compilerService.plan(basePackage);
    }

    private List<String> scanAllModules() {
        List<String> result = new ArrayList<>();
        if (!fileSystemService.exists(MODULES_DIR)) {
            log.warn("Modules directory not found: {}", MODULES_DIR);
            return result;
        }

        var moduleDirs = fileSystemService.listChildren(MODULES_DIR);
        for (var moduleDir : moduleDirs) {
            if (moduleDir.type() == ResourceType.DIRECTORY) {
                String modulePath = MODULES_DIR + "/" + moduleDir.name();
                result.addAll(collectFldFiles(modulePath));
            }
        }
        return result;
    }

    private List<String> collectFldFiles(String dirPath) {
        List<String> result = new ArrayList<>();
        if (!fileSystemService.exists(dirPath)) {
            return result;
        }

        var children = fileSystemService.listChildren(dirPath);
        for (var child : children) {
            String childPath = dirPath + "/" + child.name();
            if (child.type() == ResourceType.DIRECTORY) {
                result.addAll(collectFldFiles(childPath));
            } else if (child.name().endsWith(".fld") || child.name().endsWith(".module")) {
                result.add(childPath);
            }
        }
        return result;
    }

    private Map<String, String> loadFileContents(List<String> paths) {
        Map<String, String> result = new HashMap<>();
        for (String path : paths) {
            byte[] content = fileSystemService.readContent(path);
            result.put(path, new String(content));
        }
        return result;
    }

    private void writeGeneratedFiles(List<GeneratedFile> files) {
        for (GeneratedFile file : files) {
            try {
                fileSystemService.saveContent(file.relativePath(), file.content());
                log.debug("Written generated file: {}", file.relativePath());
            } catch (Exception e) {
                log.error("Failed to write generated file {}: {}", file.relativePath(), e.getMessage());
            }
        }
        log.info("Written {} generated files to filesystem", files.size());
    }
}