package com.flowaid.server.filesystem.domain.model;

import lombok.Getter;

@Getter
public class File extends Resource {

    private byte[] content;
    private boolean isDirty;

    public File(Resource resource, byte[] content) {
        super(resource);
        this.content = content;
    }

    public void updateContent(byte[] content) {
        this.content = content;
        this.isDirty = true;
    }
}
