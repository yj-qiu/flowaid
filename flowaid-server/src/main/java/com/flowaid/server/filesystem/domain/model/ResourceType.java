package com.flowaid.server.filesystem.domain.model;

import org.springframework.modulith.NamedInterface;

@NamedInterface("ResourceType")
public enum ResourceType {
    FILE,
    DIRECTORY
}
