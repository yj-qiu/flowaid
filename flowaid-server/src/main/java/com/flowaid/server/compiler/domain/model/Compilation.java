package com.flowaid.server.compiler.domain.model;

import com.flowaid.core.dsl.model.context.ModuleContext;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Compilation {

    private final String id;
    private final Instant createdAt;
    private CompilationStatus status;
    private ModuleContext compiledContext;
    private CompileResult compileResult;
    private GenerationPlanResult generationPlanResult;
    private GenerateResult generateResult;

    public Compilation() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
        this.status = CompilationStatus.PENDING;
    }

    public String id() {
        return id;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public CompilationStatus status() {
        return status;
    }

    public ModuleContext compiledContext() {
        return compiledContext;
    }

    public CompileResult compileResult() {
        return compileResult;
    }

    public GenerationPlanResult generationPlanResult() {
        return generationPlanResult;
    }

    public GenerateResult generateResult() {
        return generateResult;
    }

    public boolean isCompiled() {
        return status == CompilationStatus.COMPILED;
    }

    public boolean isPlanned() {
        return status == CompilationStatus.PLANNED;
    }

    public boolean isGenerated() {
        return status == CompilationStatus.GENERATED;
    }

    public boolean isFailed() {
        return status == CompilationStatus.FAILED;
    }

    public void markCompiled(ModuleContext context, CompileResult result) {
        requireStatus(CompilationStatus.PENDING);
        this.compiledContext = context;
        this.compileResult = result;
        this.status = result.success() ? CompilationStatus.COMPILED : CompilationStatus.FAILED;
    }

    public void markPlanned(GenerationPlanResult result) {
        requireStatus(CompilationStatus.COMPILED);
        this.generationPlanResult = result;
        this.status = result.success() ? CompilationStatus.PLANNED : CompilationStatus.FAILED;
    }

    public void markGenerated(GenerateResult result) {
        requireAnyStatus(CompilationStatus.PLANNED, CompilationStatus.COMPILED);
        this.generateResult = result;
        this.status = result.success() ? CompilationStatus.GENERATED : CompilationStatus.FAILED;
    }

    public void markFailed(List<DiagnosticInfo> diagnostics) {
        this.status = CompilationStatus.FAILED;
        this.compileResult = CompileResult.failed(diagnostics);
    }

    private void requireStatus(CompilationStatus expected) {
        if (this.status != expected) {
            throw new IllegalStateException(
                    "Compilation state mismatch: expected " + expected + ", current " + this.status);
        }
    }

    private void requireAnyStatus(CompilationStatus... expected) {
        for (CompilationStatus s : expected) {
            if (this.status == s) return;
        }
        throw new IllegalStateException(
                "Compilation state mismatch: expected " + java.util.Arrays.toString(expected) + ", current " + this.status);
    }
}
