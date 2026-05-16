package com.flowaid.server.versioning.infrastructure.persistence;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.flowaid.server.versioning.infrastructure.persistence.entity.FileVersionEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.type.ByteArrayTypeHandler;

import java.util.List;

@Mapper
public interface FileVersionMapper extends BaseMapper<FileVersionEntity> {

    @Select("SELECT * FROM file_versions WHERE path = #{path} ORDER BY version_number DESC LIMIT #{limit} OFFSET #{offset}")
    @Results({
        @Result(column = "content", property = "content", typeHandler = ByteArrayTypeHandler.class)
    })
    List<FileVersionEntity> selectByPath(@Param("path") String path,
                                          @Param("offset") int offset,
                                          @Param("limit") int limit);

    @Select("SELECT COUNT(*) FROM file_versions WHERE path = #{path}")
    long countByPath(@Param("path") String path);
}
