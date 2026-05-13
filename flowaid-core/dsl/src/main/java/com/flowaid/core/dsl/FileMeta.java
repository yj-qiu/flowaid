package com.flowaid.core.dsl;

public record FileMeta(String moduleName, String fileName, String relativePath) {

    public static FileMeta of(String moduleName, String fileName, String relativePath) {
        return new FileMeta(moduleName, fileName, relativePath);
    }

    @Override
    public String toString() {
        return "FileMeta{moduleName='%s', fileName='%s', relativePath='%s'}".formatted(
                moduleName, fileName, relativePath);
    }
}