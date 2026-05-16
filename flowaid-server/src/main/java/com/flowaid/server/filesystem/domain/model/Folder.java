package com.flowaid.server.filesystem.domain.model;

import com.flowaid.server.filesystem.domain.model.vo.ResourceRef;

import java.util.List;

public class Folder extends Resource {

    private final List<ResourceRef> children;

    public Folder(Resource resource, List<ResourceRef> children) {
        super(resource);
        this.children = children;
    }

    public List<ResourceRef> listChildren() {
        return children;
    }
}
