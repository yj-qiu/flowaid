package com.flowaid.server.compiler.application.service;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.server.compiler.domain.model.Compilation;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.compiler.interfaces.dto.CompileResultDto;
import com.flowaid.server.compiler.interfaces.dto.GenerateResultDto;
import com.flowaid.server.compiler.interfaces.dto.GenerationPlanResultDto;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.versioning.application.service.VersioningAppService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompilationAppService {

    private static final String MODULES_FOLDER = "modules";

    private final FileSystemService fileSystemService;
    private final VersioningAppService versioningAppService;
    private final CompilerService compilerService;

    public CompileResultDto compile() {
        Compilation compilation = compileInternal();
        return CompileResultDto.from(compilation.compileResult());
    }

    public GenerationPlanResultDto plan() {
        Compilation compilation = compileInternal();
        compilerService.plan(compilation);
        return GenerationPlanResultDto.from(compilation.generationPlanResult());
    }

    public GenerateResultDto generate() {
        Compilation compilation = compileInternal();
        compilerService.generate(compilation);
        return GenerateResultDto.from(compilation.generateResult());
    }

    public GenerateResultDto generate(String fileId) {
        Compilation compilation = compileInternal();
        compilerService.generate(compilation, fileId);
        return GenerateResultDto.from(compilation.generateResult());
    }

    public GenerateResultDto compileAndGenerate() {
        CompileResultDto compileResult = compile();
        if (!compileResult.isSuccess()) {
            return GenerateResultDto.from(GenerateResult.failed("编译失败"));
        }
        return generate();
    }

    private Compilation compileInternal() {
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
                        try {
                            byte[] content = versioningAppService.readContent(meta.relativePath());
                            fileContentsMap.put(meta, new String(content, StandardCharsets.UTF_8));
                        } catch (Exception e) {
                            log.warn("读取文件失败，跳过: {} - {}", meta.relativePath(), e.getMessage());
                        }
                    });
        }

        return compilerService.compile(allFiles, fileContentsMap);
    }
}
