package com.flowaid.server.compiler.domain.service;

import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;

import java.util.List;
import java.util.Map;

public interface CompilerService {

    CompileResult compile(List<String> dslPaths, Map<String, String> fileContents);

    GenerationPlanResult plan(String basePackage);

    GenerateResult generate(String basePackage);
}