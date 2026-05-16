package com.flowaid.server.versioning.interfaces.dto;

import com.flowaid.server.versioning.domain.model.FileVersion;

import java.util.List;

public class VersionChainDto {
    private String path;
    private int page;
    private int size;
    private long total;
    private List<VersionItemDto> versions;

    public VersionChainDto(String path, int page, int size, long total, List<VersionItemDto> versions) {
        this.path = path;
        this.page = page;
        this.size = size;
        this.total = total;
        this.versions = versions;
    }

    public static VersionChainDto from(String path, List<FileVersion> fileVersions,
                                        int page, int size, long total) {
        List<VersionItemDto> items = fileVersions.stream()
                .map(v -> new VersionItemDto(
                        v.id().value(),
                        v.versionNumber(),
                        v.parentId().value(),
                        v.contentHash(),
                        v.createdAt().toEpochMilli()
                ))
                .toList();
        return new VersionChainDto(path, page, size, total, items);
    }

    public String getPath() { return path; }
    public int getPage() { return page; }
    public int getSize() { return size; }
    public long getTotal() { return total; }
    public List<VersionItemDto> getVersions() { return versions; }
}
