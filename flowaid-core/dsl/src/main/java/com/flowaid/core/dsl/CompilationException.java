package com.flowaid.core.dsl;

import com.flowaid.core.dsl.model.core.Diagnostic;

import java.util.List;

/**
 * DSL 编译异常，包含详细的诊断信息。
 *
 * 用于在编译过程中遇到无法恢复的错误时抛出。
 * 包含行号、列号和错误描述，便于 IDE 集成和错误定位。
 */
public class CompilationException extends RuntimeException {

    private final List<Diagnostic> diagnostics;

    public CompilationException(String message) {
        super(message);
        this.diagnostics = List.of();
    }

    public CompilationException(String message, List<Diagnostic> diagnostics) {
        super(message);
        this.diagnostics = List.copyOf(diagnostics);
    }

    public CompilationException(String message, Throwable cause) {
        super(message, cause);
        this.diagnostics = List.of();
    }

    public CompilationException(List<Diagnostic> diagnostics) {
        super("DSL compilation failed with " + diagnostics.size() + " error(s)");
        this.diagnostics = List.copyOf(diagnostics);
    }

    public List<Diagnostic> getDiagnostics() {
        return diagnostics;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DslCompilationException: ").append(getMessage()).append("\n");
        for (Diagnostic diag : diagnostics) {
            sb.append("  - ").append(diag).append("\n");
        }
        return sb.toString();
    }
}