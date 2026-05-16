package com.flowaid.server.versioning.infrastructure.service;

import com.flowaid.server.filesystem.domain.model.File;
import com.flowaid.server.filesystem.domain.repository.FileRepository;
import com.flowaid.server.versioning.domain.model.FileHead;
import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;
import com.flowaid.server.versioning.domain.repository.FileHeadRepository;
import com.flowaid.server.versioning.domain.repository.FileVersionRepository;
import com.flowaid.server.versioning.domain.service.VersionGuardService;
import com.flowaid.server.versioning.infrastructure.cache.VersionCacheManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CoreVersionGuardService implements VersionGuardService {

    private final FileHeadRepository headRepository;
    private final FileVersionRepository versionRepository;
    private final VersionCacheManager cacheManager;
    private final FileRepository fileRepository;

    @Override
    public byte[] read(FilePath path) {
        Optional<byte[]> cached = cacheManager.getContent(path);
        if (cached.isPresent()) {
            return cached.get();
        }

        File file = fileRepository.read(path.value());
        byte[] content = file.getContent();

        FileHead head = headRepository.findByPath(path);
        cacheManager.put(path, content, head.headVersionId().value());

        return content;
    }

    @Override
    public void write(FilePath path, byte[] newContent, String baseVersionId) {
        FileHead head = headRepository.findByPath(path);

        FileVersion newVersion = head.createVersion(newContent, baseVersionId);
        head.advanceHead(newVersion.id());

        headRepository.saveWithNewVersion(head, newVersion);

        cacheManager.put(path, newContent, head.headVersionId().value());

        File file = fileRepository.read(path.value());
        file.updateContent(newContent);
        fileRepository.write(file);
    }

    @Override
    public List<FileVersion> listVersions(FilePath path, int page, int size) {
        int offset = (page - 1) * size;
        return versionRepository.findByPath(path, offset, size);
    }

    @Override
    public long countVersions(FilePath path) {
        return versionRepository.countByPath(path);
    }

    @Override
    public String getCurrentHeadVersionId(FilePath path) {
        FileHead head = headRepository.findByPath(path);
        return head.headVersionId().value();
    }
}
