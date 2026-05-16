package com.flowaid.server.filesystem.infrastructure.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flowaid.server.filesystem.domain.model.Resource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ResourceMapper extends BaseMapper<Resource> {
    Resource selectByPath(String path);

    int batchUpdateChildrenPath(@Param("oldPathPrefix") String oldPathPrefix,
                                 @Param("newPathPrefix") String newPathPrefix);
}
