package com.flowaid.core.dsl.model.core;

public record Diagnostic(
    DiagnosticKind kind,
    String message,
    Range range,
    String filename
) {

    public static Diagnostic error(String message, Range range, String filename) {
        return new Diagnostic(DiagnosticKind.ERROR, message, range, filename);
    }

    public static Diagnostic warning(String message, Range range, String filename) {
        return new Diagnostic(DiagnosticKind.WARNING, message, range, filename);
    }

    public boolean isError() {
        return kind == DiagnosticKind.ERROR;
    }

    public boolean isWarning() {
        return kind == DiagnosticKind.WARNING;
    }
}
