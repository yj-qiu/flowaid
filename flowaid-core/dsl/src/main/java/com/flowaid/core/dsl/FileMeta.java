package com.flowaid.core.dsl;

public record FileMeta(String moduleName, String fileName, String relativePath) {

    @Override
    public String toString() {
        return "FileMeta{moduleName='%s', fileName='%s', relativePath='%s'}".formatted(
                moduleName, fileName, relativePath);
    }
}