package com.flowaid.server.versioning.interfaces.dto;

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

    public String getPath() { return path; }
    public int getPage() { return page; }
    public int getSize() { return size; }
    public long getTotal() { return total; }
    public List<VersionItemDto> getVersions() { return versions; }
}
