package com.flowaid.server.versioning.domain.model;

public class VersionConflictException extends RuntimeException {
    private final String path;
    private final String expectedBaseVersionId;
    private final String actualHeadVersionId;

    public VersionConflictException(String path, String expectedBaseVersionId, String actualHeadVersionId) {
        super("Version conflict: path=%s, baseVersionId=%s, headVersionId=%s"
                .formatted(path, expectedBaseVersionId, actualHeadVersionId));
        this.path = path;
        this.expectedBaseVersionId = expectedBaseVersionId;
        this.actualHeadVersionId = actualHeadVersionId;
    }

    public String getPath() {
        return path;
    }

    public String getExpectedBaseVersionId() {
        return expectedBaseVersionId;
    }

    public String getActualHeadVersionId() {
        return actualHeadVersionId;
    }
}
