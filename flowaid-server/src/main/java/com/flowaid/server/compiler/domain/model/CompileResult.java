package com.flowaid.server.compiler.domain.model;

import java.util.List;

public record CompileResult(
    boolean success,
    List<String> moduleNames,
    List<DiagnosticInfo> diagnostics
) {
    public static CompileResult failed(List<DiagnosticInfo> diagnostics) {
        return new CompileResult(false, List.of(), diagnostics);
    }

    public static CompileResult succeeded(List<String> moduleNames, List<DiagnosticInfo> diagnostics) {
        return new CompileResult(true, moduleNames, diagnostics);
    }
}