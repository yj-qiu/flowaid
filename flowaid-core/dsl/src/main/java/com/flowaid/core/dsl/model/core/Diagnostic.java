package com.flowaid.core.dsl.model.core;

import com.flowaid.core.dsl.FileMeta;

public record Diagnostic(
    DiagnosticKind kind,
    String message,
    Range range,
    FileMeta fileMeta
) {

    public static Diagnostic error(String message, Range range, FileMeta fileMeta) {
        return new Diagnostic(DiagnosticKind.ERROR, message, range, fileMeta);
    }

    public static Diagnostic warning(String message, Range range, FileMeta fileMeta) {
        return new Diagnostic(DiagnosticKind.WARNING, message, range, fileMeta);
    }

    public boolean isError() {
        return kind == DiagnosticKind.ERROR;
    }

    public boolean isWarning() {
        return kind == DiagnosticKind.WARNING;
    }
}