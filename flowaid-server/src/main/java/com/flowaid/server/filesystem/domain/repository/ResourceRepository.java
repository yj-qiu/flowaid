package com.flowaid.server.filesystem.domain.repository;

import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.ResourceRef;

import java.util.List;
import java.util.Optional;

public interface ResourceRepository {
    Optional<Resource> findByPath(String relativePath);
    List<ResourceRef> listChildren(String parentPath);
    void saveContent(String relativePath, byte[] content);
    byte[] loadContent(String relativePath);
    void delete(String relativePath);
    void createDirectory(String relativePath);
    boolean exists(String relativePath);
}
