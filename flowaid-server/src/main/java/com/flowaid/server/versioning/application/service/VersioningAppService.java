package com.flowaid.server.versioning.application.service;

import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;
import com.flowaid.server.versioning.domain.service.VersionGuardService;
import com.flowaid.server.versioning.interfaces.dto.VersionChainDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VersioningAppService {

    private final VersionGuardService versionGuardService;

    public byte[] readContent(String path) {
        return versionGuardService.read(new FilePath(path));
    }

    public void writeContent(String path, byte[] content, String baseVersionId) {
        versionGuardService.write(new FilePath(path), content, baseVersionId);
    }

    public VersionChainDto getVersionHistory(String path, int page, int size) {
        FilePath filePath = new FilePath(path);
        List<FileVersion> versions = versionGuardService.listVersions(filePath, page, size);
        long total = versionGuardService.countVersions(filePath);
        return VersionChainDto.from(path, versions, page, size, total);
    }

    public String getCurrentHeadVersionId(String path) {
        return versionGuardService.getCurrentHeadVersionId(new FilePath(path));
    }
}
