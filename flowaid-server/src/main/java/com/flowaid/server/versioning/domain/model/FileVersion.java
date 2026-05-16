package com.flowaid.server.versioning.domain.model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;

public class FileVersion {
    private final VersionId id;
    private final FilePath path;
    private final long versionNumber;
    private final VersionId parentId;
    private final byte[] content;
    private final String contentHash;
    private final boolean isSnapshot;
    private final Instant createdAt;

    public FileVersion(VersionId id, FilePath path, long versionNumber, VersionId parentId,
                 byte[] content, String contentHash, boolean isSnapshot, Instant createdAt) {
        this.id = id;
        this.path = path;
        this.versionNumber = versionNumber;
        this.parentId = parentId;
        this.content = content;
        this.contentHash = contentHash;
        this.isSnapshot = isSnapshot;
        this.createdAt = createdAt;
    }

    public static FileVersion createNew(FilePath path, VersionId parentId,
                                  long versionNumber, byte[] content) {
        return new FileVersion(
                VersionId.generate(),
                path,
                versionNumber,
                parentId,
                content,
                sha256(content),
                true,
                Instant.now()
        );
    }

    private static String sha256(byte[] content) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(content);
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not available", e);
        }
    }

    public VersionId id() { return id; }
    public FilePath path() { return path; }
    public long versionNumber() { return versionNumber; }
    public VersionId parentId() { return parentId; }
    public byte[] content() { return content; }
    public String contentHash() { return contentHash; }
    public boolean isSnapshot() { return isSnapshot; }
    public Instant createdAt() { return createdAt; }
}
