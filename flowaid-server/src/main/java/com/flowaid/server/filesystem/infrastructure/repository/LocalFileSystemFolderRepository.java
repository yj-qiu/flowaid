package com.flowaid.server.filesystem.infrastructure.repository;

import com.flowaid.server.filesystem.domain.exception.ResourceException;
import com.flowaid.server.filesystem.domain.model.Folder;
import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.vo.ResourceRef;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.filesystem.domain.repository.FolderRepository;
import com.flowaid.server.filesystem.infrastructure.mapper.ResourceMapper;
import com.flowaid.server.filesystem.infrastructure.util.ResourceLockManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Slf4j
@Repository
@RequiredArgsConstructor
public class LocalFileSystemFolderRepository implements FolderRepository {

    private final Path rootPath;
    private final ResourceMapper resourceMapper;
    private final ResourceLockManager resourceLockManager;

    @Override
    public Folder read(String path) {
        Resource resource = resourceMapper.selectByPath(path);
        if (resource == null) {
            throw new ResourceException("Resource not found: " + path);
        }

        final long resourceId = resource.getId();

        return resourceLockManager.sharedLock(resourceId, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Path folderPath = rootPath.resolve(lockedResource.getPath());
            ensureFolder(folderPath);

            List<ResourceRef> children = new ArrayList<>();
            try (Stream<Path> list = Files.list(folderPath)) {
                list.forEach(child -> {
                    String name = child.getFileName().toString();
                    ResourceType resourceType = Files.isDirectory(child) ? ResourceType.DIRECTORY : ResourceType.FILE;
                    children.add(new ResourceRef(name, resourceType));
                });
            } catch (IOException e) {
                throw new ResourceException("Exception while reading folder: " + folderPath, e);
            }

            return new Folder(lockedResource, children);
        });
    }

    @Override
    public Folder create(String path) {
        if (exists(path)) {
            throw new ResourceException("Folder already exists: " + path);
        }

        String parentPath = getParentPath(path);
        Resource parentResource = resourceMapper.selectByPath(parentPath);
        if (parentResource == null) {
            throw new ResourceException("Parent directory not found: " + parentPath);
        }

        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(parentResource.getId(), false);

        final long parentId = parentResource.getId();

        return resourceLockManager.multiLock(locks, () -> {
            Resource lockedParent = resourceMapper.selectById(parentId);
            if (lockedParent == null) {
                throw new ResourceException("Parent directory not found by id: " + parentId);
            }

            String lockedParentPath = lockedParent.getPath();
            String lockedPath = getChildPath(lockedParentPath, path);

            Path folderPath = rootPath.resolve(lockedPath);

            try {
                Files.createDirectories(folderPath);
            } catch (IOException e) {
                throw new ResourceException("Exception while creating folder: " + folderPath, e);
            }

            Resource newResource = new Resource(lockedParent.getId(), lockedPath);
            newResource.setType(ResourceType.DIRECTORY);
            resourceMapper.insert(newResource);

            return new Folder(newResource, new ArrayList<>());
        });
    }

    @Override
    public void delete(String path) {
        Resource resource = resourceMapper.selectByPath(path);
        if (resource == null) {
            throw new ResourceException("Resource not found: " + path);
        }

        final long resourceId = resource.getId();

        resourceLockManager.exclusiveLock(resourceId, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Path folderPath = rootPath.resolve(lockedResource.getPath());
            ensureFolder(folderPath);

            try {
                if (Files.exists(folderPath)) {
                    try (Stream<Path> list = Files.list(folderPath)) {
                        if (list.findFirst().isPresent()) {
                            throw new ResourceException("Folder is not empty: " + path);
                        }
                    }
                }
                Files.delete(folderPath);
                resourceMapper.deleteById(lockedResource.getId());
            } catch (IOException e) {
                throw new ResourceException("Exception while deleting folder: " + folderPath, e);
            }
        });
    }

    @Override
    public void move(String oldPath, String newPath) {
        Resource oldResource = resourceMapper.selectByPath(oldPath);
        if (oldResource == null) {
            throw new ResourceException("Resource not found: " + oldPath);
        }

        String oldParentPath = getParentPath(oldPath);
        String newParentPath = getParentPath(newPath);
        Resource oldParentResource = resourceMapper.selectByPath(oldParentPath);
        Resource newParentResource = resourceMapper.selectByPath(newParentPath);

        if (oldParentResource == null) {
            throw new ResourceException("Source directory not found: " + oldParentPath);
        }
        if (newParentResource == null) {
            throw new ResourceException("Target directory not found: " + newParentPath);
        }

        Path newFolderPath = rootPath.resolve(newPath);
        if (Files.exists(newFolderPath)) {
            throw new ResourceException("Folder already exists: " + newPath);
        }

        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(oldResource.getId(), true);
        locks.put(oldParentResource.getId(), false);
        locks.put(newParentResource.getId(), false);

        final long resourceId = oldResource.getId();
        final long oldParentId = oldParentResource.getId();
        final long newParentId = newParentResource.getId();

        resourceLockManager.multiLock(locks, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Resource lockedOldParent = resourceMapper.selectById(oldParentId);
            Resource lockedNewParent = resourceMapper.selectById(newParentId);

            if (lockedOldParent == null || lockedNewParent == null) {
                throw new ResourceException("Parent directory not found");
            }

            String lockedOldParentPath = lockedOldParent.getPath();
            String lockedOldPath = getChildPath(lockedOldParentPath, oldPath);

            Path oldFolderPath = rootPath.resolve(lockedOldPath);
            ensureFolder(oldFolderPath);

            try {
                String lockedNewPath = getChildPath(lockedNewParent.getPath(), newPath);
                Path newFolderPathLocked = rootPath.resolve(lockedNewPath);
                Files.move(oldFolderPath, newFolderPathLocked);

                String oldPathPrefix = lockedOldPath + "/";
                String newPathPrefix = lockedNewPath + "/";
                resourceMapper.batchUpdateChildrenPath(oldPathPrefix, newPathPrefix);

                lockedResource.setPath(lockedNewPath);
                lockedResource.setParentId(lockedNewParent.getId());
                resourceMapper.updateById(lockedResource);
            } catch (IOException e) {
                throw new ResourceException("Exception while moving folder: " + oldFolderPath, e);
            }
        });
    }

    private void ensureFolder(Path folderPath) {
        if (!Files.exists(folderPath)) {
            throw new ResourceException("Folder not found: " + folderPath);
        }

        if (Files.isRegularFile(folderPath)) {
            throw new ResourceException("Path is not a directory: " + folderPath);
        }
    }

    private String getParentPath(String path) {
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash <= 0) {
            return "/";
        }
        return path.substring(0, lastSlash);
    }

    private String getChildPath(String parentPath, String originalPath) {
        if ("/".equals(parentPath)) {
            return originalPath.startsWith("/") ? originalPath : "/" + originalPath;
        }
        return parentPath + originalPath.substring(originalPath.lastIndexOf('/'));
    }

    private boolean exists(String path) {
        Path folderPath = rootPath.resolve(path);
        return Files.exists(folderPath) && Files.isDirectory(folderPath);
    }
}
