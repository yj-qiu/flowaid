package com.flowaid.server.versioning.domain.model;

import java.util.Objects;

public record FilePath(String value) {
    public FilePath {
        Objects.requireNonNull(value, "path must not be null");
    }
}
