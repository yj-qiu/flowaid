package com.flowaid.server.versioning.interfaces.dto;

public class VersionItemDto {
    private String id;
    private long versionNumber;
    private String parentId;
    private String contentHash;
    private long createdAt;

    public VersionItemDto(String id, long versionNumber, String parentId,
                           String contentHash, long createdAt) {
        this.id = id;
        this.versionNumber = versionNumber;
        this.parentId = parentId;
        this.contentHash = contentHash;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public long getVersionNumber() { return versionNumber; }
    public String getParentId() { return parentId; }
    public String getContentHash() { return contentHash; }
    public long getCreatedAt() { return createdAt; }
}
