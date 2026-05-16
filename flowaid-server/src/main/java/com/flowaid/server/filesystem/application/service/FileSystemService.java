package com.flowaid.server.filesystem.application.service;

import com.flowaid.server.filesystem.domain.model.File;
import com.flowaid.server.filesystem.domain.model.Folder;
import com.flowaid.server.filesystem.domain.model.vo.ResourceRef;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.filesystem.domain.repository.FileRepository;
import com.flowaid.server.filesystem.domain.repository.FolderRepository;
import com.flowaid.server.filesystem.interfaces.dto.ResourceItemDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class FileSystemService {

    private final FileRepository fileRepository;
    private final FolderRepository folderRepository;

    public Folder readFolder(String path) {
        return folderRepository.read(path);
    }

    public Folder createFolder(String path) {
        return folderRepository.create(path);
    }

    public void deleteFolder(String path) {
        folderRepository.delete(path);
    }

    public void moveFolder(String oldPath, String newPath) {
        folderRepository.move(oldPath, newPath);
    }

    public File createFile(String path) {
        return fileRepository.create(path);
    }

    public void deleteFile(String path) {
        fileRepository.delete(path);
    }

    public void moveFile(String oldPath, String newPath) {
        fileRepository.move(oldPath, newPath);
    }

    public boolean exists(String path) {
        return fileRepository.exists(path);
    }

    public Stream<ResourceItemDto> list(String path) {
        Folder folder = folderRepository.read(path);
        List<ResourceItemDto> result = new ArrayList<>();

        for (ResourceRef child : folder.listChildren()) {
            String childPath = path.isEmpty() ? child.name() : path + "/" + child.name();
            result.add(new ResourceItemDto(
                child.name(),
                child.type(),
                childPath,
                null
            ));
        }

        return result.stream();
    }

    public void list(String path, Consumer<ResourceItemDto> action) {
        list(path).forEach(action);
    }

    public Stream<ResourceItemDto> walk(String path) {
        return walkRecursive(path).stream();
    }

    public void walk(String path, Consumer<ResourceItemDto> action) {
        walk(path).forEach(action);
    }

    private List<ResourceItemDto> walkRecursive(String path) {
        List<ResourceItemDto> result = new ArrayList<>();

        Folder folder = folderRepository.read(path);

        for (ResourceRef child : folder.listChildren()) {
            String childPath = path.isEmpty() ? child.name() : path + "/" + child.name();

            ResourceItemDto dto = new ResourceItemDto(
                child.name(),
                child.type(),
                childPath,
                null
            );

            result.add(dto);

            if (child.type() == ResourceType.DIRECTORY) {
                result.addAll(walkRecursive(childPath));
            }
        }

        return result;
    }
}