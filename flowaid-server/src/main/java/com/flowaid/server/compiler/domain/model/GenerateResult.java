package com.flowaid.server.compiler.domain.model;

import java.util.List;

public record GenerateResult(
    boolean success,
    List<GeneratedFile> files,
    List<DiagnosticInfo> diagnostics
) {
    public static GenerateResult failed(List<DiagnosticInfo> diagnostics) {
        return new GenerateResult(false, List.of(), diagnostics);
    }

    public static GenerateResult succeeded(List<GeneratedFile> files) {
        return new GenerateResult(true, files, List.of());
    }
}