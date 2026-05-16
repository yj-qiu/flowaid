package com.flowaid.server.versioning.infrastructure.repository;

import com.flowaid.server.versioning.domain.model.FileHead;
import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;
import com.flowaid.server.versioning.domain.model.VersionId;
import com.flowaid.server.versioning.domain.repository.FileHeadRepository;
import com.flowaid.server.versioning.infrastructure.persistence.FileHeadMapper;
import com.flowaid.server.versioning.infrastructure.persistence.FileVersionMapper;
import com.flowaid.server.versioning.infrastructure.persistence.entity.FileHeadEntity;
import com.flowaid.server.versioning.infrastructure.persistence.entity.FileVersionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class DataSourceFileHeadRepository implements FileHeadRepository {

    private final FileHeadMapper headMapper;
    private final FileVersionMapper versionMapper;

    @Override
    public FileHead findByPath(FilePath path) {
        FileHeadEntity entity = headMapper.selectById(path.value());
        if (entity == null) {
            FileHead newHead = new FileHead(path);
            FileHeadEntity newEntity = toEntity(newHead);
            headMapper.insert(newEntity);
            return newHead;
        }
        return toDomain(entity);
    }

    @Transactional
    @Override
    public void saveWithNewVersion(FileHead fileHead, FileVersion newVersion) {
        FileVersionEntity versionEntity = new FileVersionEntity(
                newVersion.id().value(),
                newVersion.path().value(),
                newVersion.versionNumber(),
                newVersion.parentId().value(),
                newVersion.content(),
                newVersion.contentHash(),
                newVersion.isSnapshot() ? 1 : 0,
                newVersion.createdAt().toEpochMilli()
        );
        versionMapper.insert(versionEntity);

        FileHeadEntity headEntity = new FileHeadEntity(
                fileHead.path().value(),
                fileHead.headVersionId().value(),
                fileHead.versionNumber(),
                System.currentTimeMillis()
        );
        headMapper.updateById(headEntity);
    }

    @Override
    public void updateHead(FileHead fileHead) {
        FileHeadEntity entity = new FileHeadEntity(
                fileHead.path().value(),
                fileHead.headVersionId().value(),
                fileHead.versionNumber(),
                System.currentTimeMillis()
        );
        headMapper.updateById(entity);
    }

    private FileHead toDomain(FileHeadEntity entity) {
        return new FileHead(
                new FilePath(entity.getPath()),
                new VersionId(entity.getHeadVersionId()),
                entity.getVersionNumber()
        );
    }

    private FileHeadEntity toEntity(FileHead domain) {
        return new FileHeadEntity(
                domain.path().value(),
                domain.headVersionId().value(),
                domain.versionNumber(),
                System.currentTimeMillis()
        );
    }
}
