package com.flowaid.server.compiler.domain.model;

import java.util.List;

public record GenerateResult(
    boolean success,
    String message,
    List<GeneratedFile> files
) {
    public static GenerateResult failed(String message) {
        return new GenerateResult(false, message, List.of());
    }

    public static GenerateResult succeeded(List<GeneratedFile> files) {
        return new GenerateResult(true, "OK", files);
    }
}