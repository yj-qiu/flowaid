package com.flowaid.server.versioning.infrastructure.persistence.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.ibatis.type.ByteArrayTypeHandler;

@TableName("file_versions")
public class FileVersionEntity {
    @TableId(type = IdType.INPUT)
    private String id;
    private String path;
    private Long versionNumber;
    private String parentId;
    @TableField(typeHandler = ByteArrayTypeHandler.class)
    private byte[] content;
    private String contentHash;
    private Integer isSnapshot;
    private Long createdAt;

    public FileVersionEntity() {}

    public FileVersionEntity(String id, String path, Long versionNumber, String parentId,
                              byte[] content, String contentHash, Integer isSnapshot, Long createdAt) {
        this.id = id;
        this.path = path;
        this.versionNumber = versionNumber;
        this.parentId = parentId;
        this.content = content;
        this.contentHash = contentHash;
        this.isSnapshot = isSnapshot;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public Long getVersionNumber() { return versionNumber; }
    public void setVersionNumber(Long versionNumber) { this.versionNumber = versionNumber; }
    public String getParentId() { return parentId; }
    public void setParentId(String parentId) { this.parentId = parentId; }
    public byte[] getContent() { return content; }
    public void setContent(byte[] content) { this.content = content; }
    public String getContentHash() { return contentHash; }
    public void setContentHash(String contentHash) { this.contentHash = contentHash; }
    public Integer getIsSnapshot() { return isSnapshot; }
    public void setIsSnapshot(Integer isSnapshot) { this.isSnapshot = isSnapshot; }
    public Long getCreatedAt() { return createdAt; }
    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }
}
