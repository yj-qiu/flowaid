package com.flowaid.server.versioning.infrastructure.persistence.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("file_heads")
public class FileHeadEntity {
    @TableId(type = IdType.INPUT)
    private String path;
    private String headVersionId;
    private Long versionNumber;
    private Long updatedAt;

    public FileHeadEntity() {}

    public FileHeadEntity(String path, String headVersionId, Long versionNumber, Long updatedAt) {
        this.path = path;
        this.headVersionId = headVersionId;
        this.versionNumber = versionNumber;
        this.updatedAt = updatedAt;
    }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public String getHeadVersionId() { return headVersionId; }
    public void setHeadVersionId(String headVersionId) { this.headVersionId = headVersionId; }
    public Long getVersionNumber() { return versionNumber; }
    public void setVersionNumber(Long versionNumber) { this.versionNumber = versionNumber; }
    public Long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Long updatedAt) { this.updatedAt = updatedAt; }
}
