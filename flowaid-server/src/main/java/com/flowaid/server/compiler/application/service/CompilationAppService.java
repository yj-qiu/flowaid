package com.flowaid.server.compiler.application.service;

import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.compiler.infrastructure.CompilerConfig;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompilationAppService {

    private final CompilerService compilerService;
    private final FileSystemService fileSystemService;
    private final CompilerConfig compilerConfig;

    public CompileResult compile() {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    public GenerationPlanResult plan() {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    public GenerateResult generate(String fileId) {
        throw new UnsupportedOperationException("Not implemented yet.");

    }

    public GenerateResult compileAndGenerate() {
        throw new UnsupportedOperationException("Not implemented yet.");

    }
}