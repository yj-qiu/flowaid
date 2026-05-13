package com.flowaid.server.compiler.domain.service;

import com.flowaid.core.engine.CodeGenerator;
import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.dsl.model.context.ModuleContext;

public interface CodeGeneratorFactory {
    CodeGenerator create(ModuleContext context, GenerationConfig config);
}