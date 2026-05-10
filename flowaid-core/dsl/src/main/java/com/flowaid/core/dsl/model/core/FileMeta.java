package com.flowaid.core.dsl.model.core;

public abstract class FileMeta {

    public abstract String moduleName();

    public abstract String fileName();

    public abstract String relativePath();

    public static FileMeta of(String moduleName, String fileName, String relativePath) {
        return new FileMeta() {
            @Override
            public String moduleName() {
                return moduleName;
            }

            @Override
            public String fileName() {
                return fileName;
            }

            @Override
            public String relativePath() {
                return relativePath;
            }

            @Override
            public String toString() {
                return relativePath;
            }
        };
    }
}
