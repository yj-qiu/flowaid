package com.flowaid.server.versioning.infrastructure.repository;

import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;
import com.flowaid.server.versioning.domain.model.VersionId;
import com.flowaid.server.versioning.domain.repository.FileVersionRepository;
import com.flowaid.server.versioning.infrastructure.persistence.FileVersionMapper;
import com.flowaid.server.versioning.infrastructure.persistence.entity.FileVersionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DataSourceFileVersionRepository implements FileVersionRepository {

    private final FileVersionMapper versionMapper;

    @Override
    public Optional<FileVersion> findById(VersionId id) {
        FileVersionEntity entity = versionMapper.selectById(id.value());
        return Optional.ofNullable(entity).map(this::toDomain);
    }

    @Override
    public List<FileVersion> findByPath(FilePath path, int offset, int limit) {
        return versionMapper.selectByPath(path.value(), offset, limit)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public long countByPath(FilePath path) {
        return versionMapper.countByPath(path.value());
    }

    private FileVersion toDomain(FileVersionEntity entity) {
        String parentId = entity.getParentId();
        VersionId parent = parentId != null ? new VersionId(parentId) : new VersionId("");
        return new FileVersion(
                new VersionId(entity.getId()),
                new FilePath(entity.getPath()),
                entity.getVersionNumber(),
                parent,
                entity.getContent(),
                entity.getContentHash(),
                entity.getIsSnapshot() != null && entity.getIsSnapshot() == 1,
                Instant.ofEpochMilli(entity.getCreatedAt())
        );
    }
}
