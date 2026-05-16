package com.flowaid.server.versioning.domain.model;

public class FileHead {
    private FilePath path;
    private VersionId headVersionId;
    private long versionNumber;

    public FileHead(FilePath path) {
        this.path = path;
        this.headVersionId = VersionId.generate();
        this.versionNumber = 0;
    }

    public FileHead(FilePath path, VersionId headVersionId, long versionNumber) {
        this.path = path;
        this.headVersionId = headVersionId;
        this.versionNumber = versionNumber;
    }

    public FileVersion createVersion(byte[] newContent, String baseVersionId) {
        if (this.versionNumber > 0 && !this.headVersionId.value().equals(baseVersionId)) {
            throw new VersionConflictException(
                    path.value(), baseVersionId, headVersionId.value());
        }
        this.versionNumber++;
        return FileVersion.createNew(this.path, this.headVersionId,
                this.versionNumber, newContent);
    }

    public void advanceHead(VersionId newVersionId) {
        this.headVersionId = newVersionId;
    }

    public FilePath path() { return path; }
    public VersionId headVersionId() { return headVersionId; }
    public long versionNumber() { return versionNumber; }
}
