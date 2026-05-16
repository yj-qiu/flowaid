package com.flowaid.server.versioning.infrastructure.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flowaid.server.versioning.infrastructure.persistence.entity.FileHeadEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FileHeadMapper extends BaseMapper<FileHeadEntity> {
}
