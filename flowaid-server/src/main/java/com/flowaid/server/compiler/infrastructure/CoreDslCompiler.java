package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.engine.CodeGenerator;
import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;
import com.flowaid.server.compiler.domain.service.CodeGeneratorFactory;
import com.flowaid.server.compiler.domain.service.CompilerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
public class CoreDslCompiler implements CompilerService {

    private final CodeGeneratorFactory codeGeneratorFactory;
    private CodeGenerator currentGenerator;
    private ModuleContext compiledContext;

    @Override
    public CompileResult compile(List<String> dslPaths, Map<String, String> fileContents) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @Override
    public GenerationPlanResult plan() {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @Override
    public GenerateResult generate() {
        throw new UnsupportedOperationException("Not implemented yet.");
    }
}