package com.flowaid.server.compiler.domain.model;

import java.util.List;

public record GenerationPlanResult(
    boolean success,
    List<PlanTask> tasks,
    List<DiagnosticInfo> diagnostics
) {
    public record PlanTask(
        String fileId,
        String fileName,
        String moduleName,
        String type,
        String relativePath
    ) {}

    public static GenerationPlanResult failed(List<DiagnosticInfo> diagnostics) {
        return new GenerationPlanResult(false, List.of(), diagnostics);
    }

    public static GenerationPlanResult succeeded(List<PlanTask> tasks) {
        return new GenerationPlanResult(true, tasks, List.of());
    }
}