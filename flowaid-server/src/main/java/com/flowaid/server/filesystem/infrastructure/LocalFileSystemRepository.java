package com.flowaid.server.filesystem.infrastructure;

import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.ResourceRef;
import com.flowaid.server.filesystem.domain.repository.ResourceRepository;
import com.flowaid.server.filesystem.domain.model.ResourceType;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class LocalFileSystemRepository implements ResourceRepository {

    private final Path rootPath;

    public LocalFileSystemRepository(String rootPath) {
        this.rootPath = Path.of(rootPath);
        log.info("LocalFileSystemRepository initialized with rootPath: {}", rootPath);
    }

    private String normalize(String relativePath) {
        return relativePath.startsWith("/") ? relativePath.substring(1) : relativePath;
    }

    @Override
    public Optional<Resource> findByPath(String relativePath) {
        String normalized = normalize(relativePath);
        Path fullPath = rootPath.resolve(normalized);
        log.debug("findByPath called with relativePath: {}, normalized: {}, fullPath: {}", relativePath, normalized, fullPath);
        if (!Files.exists(fullPath)) {
            log.debug("Path does not exist: {}", fullPath);
            return Optional.empty();
        }
        ResourceType type = Files.isDirectory(fullPath) ? ResourceType.DIRECTORY : ResourceType.FILE;
        return Optional.of(new Resource(relativePath, type));
    }

    @Override
    public List<ResourceRef> listChildren(String parentPath) {
        if (parentPath.isEmpty()) {
            return listRoot();
        }
        String normalized = normalize(parentPath);
        Path fullPath = rootPath.resolve(normalized);
        log.debug("listChildren called with parentPath: {}, normalized: {}, fullPath: {}", parentPath, normalized, fullPath);
        if (!Files.isDirectory(fullPath)) {
            log.debug("Not a directory: {}", fullPath);
            return List.of();
        }
        try {
            List<ResourceRef> children = Files.list(fullPath)
                    .map(p -> new ResourceRef(
                            p.getFileName().toString(),
                            Files.isDirectory(p) ? ResourceType.DIRECTORY : ResourceType.FILE))
                    .collect(Collectors.toList());
            log.debug("Found {} children in {}", children.size(), fullPath);
            return children;
        } catch (IOException e) {
            log.error("Failed to list children of {}: {}", fullPath, e.getMessage());
            return List.of();
        }
    }

    private List<ResourceRef> listRoot() {
        log.debug("listRoot called, fullPath: {}", rootPath);
        if (!Files.isDirectory(rootPath)) {
            log.debug("Root is not a directory: {}", rootPath);
            return List.of();
        }
        try {
            List<ResourceRef> children = Files.list(rootPath)
                    .map(p -> new ResourceRef(
                            p.getFileName().toString(),
                            Files.isDirectory(p) ? ResourceType.DIRECTORY : ResourceType.FILE))
                    .collect(Collectors.toList());
            log.debug("Found {} children in root", children.size());
            return children;
        } catch (IOException e) {
            log.error("Failed to list root {}: {}", rootPath, e.getMessage());
            return List.of();
        }
    }

    @Override
    public void saveContent(String relativePath, byte[] content) {
        String normalized = normalize(relativePath);
        Path fullPath = rootPath.resolve(normalized);
        log.info("saveContent called with relativePath: {}, normalized: {}, fullPath: {}", relativePath, normalized, fullPath);
        try {
            Files.createDirectories(fullPath.getParent());
            Files.write(fullPath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            log.info("File saved successfully: {}", fullPath);
        } catch (IOException e) {
            log.error("Failed to save file {}: {}", fullPath, e.getMessage());
            throw new RuntimeException("Failed to save file: " + normalized, e);
        }
    }

    @Override
    public byte[] loadContent(String relativePath) {
        String normalized = normalize(relativePath);
        Path fullPath = rootPath.resolve(normalized);
        log.debug("loadContent called with relativePath: {}, normalized: {}, fullPath: {}", relativePath, normalized, fullPath);
        try {
            byte[] content = Files.readAllBytes(fullPath);
            log.debug("File loaded successfully: {}, size: {} bytes", fullPath, content.length);
            return content;
        } catch (IOException e) {
            log.error("Failed to load file {}: {}", fullPath, e.getMessage());
            throw new RuntimeException("Failed to load file: " + normalized, e);
        }
    }

    @Override
    public void delete(String relativePath) {
        String normalized = normalize(relativePath);
        Path fullPath = rootPath.resolve(normalized);
        log.info("delete called with relativePath: {}, normalized: {}, fullPath: {}", relativePath, normalized, fullPath);
        try {
            Files.delete(fullPath);
            log.info("Deleted successfully: {}", fullPath);
        } catch (IOException e) {
            log.error("Failed to delete {}: {}", fullPath, e.getMessage());
            throw new RuntimeException("Failed to delete: " + normalized, e);
        }
    }

    @Override
    public void createDirectory(String relativePath) {
        String normalized = normalize(relativePath);
        Path fullPath = rootPath.resolve(normalized);
        log.info("createDirectory called with relativePath: {}, normalized: {}, fullPath: {}", relativePath, normalized, fullPath);
        try {
            Files.createDirectories(fullPath);
            log.info("Directory created successfully: {}", fullPath);
        } catch (IOException e) {
            log.error("Failed to create directory {}: {}", fullPath, e.getMessage());
            throw new RuntimeException("Failed to create directory: " + normalized, e);
        }
    }

    @Override
    public boolean exists(String relativePath) {
        String normalized = normalize(relativePath);
        Path fullPath = rootPath.resolve(normalized);
        boolean exists = Files.exists(fullPath);
        log.debug("exists called with relativePath: {}, normalized: {}, fullPath: {}, result: {}", relativePath, normalized, fullPath, exists);
        return exists;
    }
}
