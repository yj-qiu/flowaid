package com.flowaid.server.filesystem.infrastructure.repository;

import com.flowaid.server.filesystem.domain.exception.ResourceException;
import com.flowaid.server.filesystem.domain.model.File;
import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.repository.FileRepository;
import com.flowaid.server.filesystem.infrastructure.mapper.ResourceMapper;
import com.flowaid.server.filesystem.infrastructure.util.ResourceLockManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Repository
@RequiredArgsConstructor
public class LocalFileSystemFileRepository implements FileRepository {

    private final Path rootPath;
    private final ResourceMapper resourceMapper;
    private final ResourceLockManager resourceLockManager;

    @Override
    public File read(String path) {
        Resource resource = resourceMapper.selectByPath(path);
        if (resource == null) {
            throw new ResourceException("Resource not found: " + path);
        }

        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(resource.getId(), false);

        Resource parentResource = resourceMapper.selectByPath(getParentPath(path));
        if (parentResource != null) {
            locks.put(parentResource.getId(), false);
        }

        final long resourceId = resource.getId();

        return resourceLockManager.multiLock(locks, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Path filePath = rootPath.resolve(lockedResource.getPath());
            ensureFile(filePath);

            byte[] content;
            try {
                content = Files.readAllBytes(filePath);
            } catch (IOException e) {
                throw new ResourceException("Exception while reading file: " + filePath, e);
            }

            return new File(lockedResource, content);
        });
    }

    @Override
    public void write(File file) {
        Resource resource = resourceMapper.selectByPath(file.getPath());
        if (resource == null) {
            throw new ResourceException("Resource not found: " + file.getPath());
        }

        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(resource.getId(), true);

        Resource parentResource = resourceMapper.selectByPath(getParentPath(file.getPath()));
        if (parentResource != null) {
            locks.put(parentResource.getId(), false);
        }

        final long resourceId = resource.getId();

        resourceLockManager.multiLock(locks, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Path filePath = rootPath.resolve(lockedResource.getPath());
            ensureFile(filePath);

            try {
                Files.write(filePath, file.getContent(), StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException e) {
                throw new ResourceException("Exception while writing file: " + filePath, e);
            }
        });
    }

    @Override
    public File create(String path) {
        if (exists(path)) {
            throw new ResourceException("File already exists: " + path);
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

            String lockedPath = getChildPath(lockedParent.getPath(), path);

            Path filePath = rootPath.resolve(lockedPath);

            try {
                Files.createFile(filePath);
            } catch (IOException e) {
                throw new ResourceException("Exception while creating file: " + filePath, e);
            }

            Resource newResource = new Resource(lockedParent.getId(), lockedPath);
            resourceMapper.insert(newResource);

            return new File(newResource, new byte[0]);
        });
    }

    @Override
    public void delete(String path) {
        Resource resource = resourceMapper.selectByPath(path);
        if (resource == null) {
            throw new ResourceException("Resource not found: " + path);
        }

        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(resource.getId(), true);

        Resource parentResource = resourceMapper.selectByPath(getParentPath(path));
        if (parentResource != null) {
            locks.put(parentResource.getId(), false);
        }

        final long resourceId = resource.getId();

        resourceLockManager.multiLock(locks, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Path filePath = rootPath.resolve(lockedResource.getPath());
            ensureFile(filePath);

            try {
                Files.delete(filePath);
                resourceMapper.deleteById(lockedResource.getId());
            } catch (IOException e) {
                throw new ResourceException("Exception while deleting file: " + filePath, e);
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

        Path newFilePath = rootPath.resolve(newPath);
        if (Files.exists(newFilePath)) {
            throw new ResourceException("File already exists: " + newPath);
        }

        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(oldResource.getId(), true);
        locks.put(oldParentResource.getId(), false);
        locks.put(newParentResource.getId(), false);

        final long resourceId = oldResource.getId();
        final long newParentId = newParentResource.getId();

        resourceLockManager.multiLock(locks, () -> {
            Resource lockedResource = resourceMapper.selectById(resourceId);
            if (lockedResource == null) {
                throw new ResourceException("Resource not found by id: " + resourceId);
            }

            Resource lockedNewParent = resourceMapper.selectById(newParentId);
            if (lockedNewParent == null) {
                throw new ResourceException("Target directory not found by id: " + newParentId);
            }

            Path oldFilePath = rootPath.resolve(lockedResource.getPath());
            ensureFile(oldFilePath);

            try {
                String lockedNewPath = getChildPath(lockedNewParent.getPath(), newPath);
                Path newFilePathLocked = rootPath.resolve(lockedNewPath);
                Files.move(oldFilePath, newFilePathLocked);

                lockedResource.setPath(lockedNewPath);
                lockedResource.setParentId(lockedNewParent.getId());
                resourceMapper.updateById(lockedResource);
            } catch (IOException e) {
                throw new ResourceException("Exception while moving file: " + oldFilePath, e);
            }
        });
    }

    @Override
    public boolean exists(String path) {
        Path filePath = rootPath.resolve(path);
        return Files.exists(filePath) && Files.isRegularFile(filePath);
    }

    private void ensureFile(Path filePath) {
        if (!Files.exists(filePath)) {
            throw new ResourceException("File not found: " + filePath);
        }

        if (Files.isDirectory(filePath)) {
            throw new ResourceException("Path is not a file: " + filePath);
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
}
