package com.flowaid.server.compiler.domain.model;

import java.util.List;

public record GenerationPlanResult(
    boolean success,
    String message,
    List<PlanTask> tasks
) {
    public record PlanTask(
        String fileId,
        String fileName,
        String moduleName,
        String type,
        String relativePath
    ) {}

    public static GenerationPlanResult failed(String message) {
        return new GenerationPlanResult(false , message, List.of());
    }

    public static GenerationPlanResult succeeded(List<PlanTask> tasks) {
        return new GenerationPlanResult(true, "OK", tasks);
    }
}