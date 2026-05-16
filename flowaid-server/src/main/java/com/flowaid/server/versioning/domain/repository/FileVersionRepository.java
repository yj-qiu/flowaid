package com.flowaid.server.versioning.domain.repository;

import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;
import com.flowaid.server.versioning.domain.model.VersionId;

import java.util.List;
import java.util.Optional;

public interface FileVersionRepository {
    Optional<FileVersion> findById(VersionId id);

    List<FileVersion> findByPath(FilePath path, int offset, int limit);

    long countByPath(FilePath path);
}
