package com.flowaid.server.compiler.domain.model;

public record GeneratedFile(
    String fileId,
    String fileName,
    String moduleName,
    String type,
    byte[] content,
    String relativePath
) {
}