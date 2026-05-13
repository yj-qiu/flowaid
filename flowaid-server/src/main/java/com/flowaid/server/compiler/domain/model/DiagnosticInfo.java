package com.flowaid.server.compiler.domain.model;

public record DiagnosticInfo(
    String level,
    String message,
    String source,
    int line,
    int column
) {
    public static DiagnosticInfo error(String message, String source, int line, int column) {
        return new DiagnosticInfo("ERROR", message, source, line, column);
    }

    public static DiagnosticInfo warning(String message, String source, int line, int column) {
        return new DiagnosticInfo("WARNING", message, source, line, column);
    }

    public static DiagnosticInfo error(String message) {
        return new DiagnosticInfo("ERROR", message, "", 0, 0);
    }

    public static DiagnosticInfo warning(String message) {
        return new DiagnosticInfo("WARNING", message, "", 0, 0);
    }

    public boolean isError() {
        return "ERROR".equals(level);
    }
}