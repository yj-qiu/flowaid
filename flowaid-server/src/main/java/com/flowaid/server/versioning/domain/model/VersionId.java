package com.flowaid.server.versioning.domain.model;

import java.util.Objects;
import java.util.UUID;

public record VersionId(String value) {
    public VersionId {
        Objects.requireNonNull(value, "versionId must not be null");
    }

    public static VersionId generate() {
        return new VersionId(UUID.randomUUID().toString());
    }
}
