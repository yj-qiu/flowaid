package com.flowaid.server.versioning.domain.repository;

import com.flowaid.server.versioning.domain.model.FileHead;
import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;

public interface FileHeadRepository {
    FileHead findByPath(FilePath path);

    void saveWithNewVersion(FileHead fileHead, FileVersion newVersion);

    void updateHead(FileHead fileHead);
}
