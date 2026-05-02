package com.flowaid.core.dsl.model.core;

public record Diagnostic(
    DiagnosticKind kind,
    String message,
    Range range
) {

    public static Diagnostic error(String message, Range range) {
        return new Diagnostic(DiagnosticKind.ERROR, message, range);
    }

    public static Diagnostic warning(String message, Range range) {
        return new Diagnostic(DiagnosticKind.WARNING, message, range);
    }

    public boolean isError() {
        return kind == DiagnosticKind.ERROR;
    }

    public boolean isWarning() {
        return kind == DiagnosticKind.WARNING;
    }
}
