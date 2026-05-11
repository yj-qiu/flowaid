package com.flowaid.server.filesystem.domain.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class Resource {
    private final String path;
    private final ResourceType type;
    private byte[] content;
    private List<ResourceRef> children;
    private boolean dirty;

    public Resource(String path, ResourceType type) {
        this.path = path;
        this.type = type;
    }

    public boolean isDirectory() {
        return type == ResourceType.DIRECTORY;
    }

    public boolean isFile() {
        return type == ResourceType.FILE;
    }

    public boolean hasContent() {
        return content != null;
    }

    public void markClean() {
        this.dirty = false;
    }
}
