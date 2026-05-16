package com.flowaid.server.filesystem.domain.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Resource {
    @TableId(type = IdType.ASSIGN_ID)
    private long id;

    /** 父文件夹ID */
    private long parentId;

    /** 映射物理路径 */
    private String path;

    /** 资源类型 */
    private ResourceType type;

    public Resource(long parentId, String path) {
        this.parentId = parentId;
        this.path = path;
        this.type = ResourceType.FILE;
    }

    public Resource(Resource resource) {
        this.id = resource.getId();
        this.parentId = resource.getParentId();
        this.path = resource.getPath();
        this.type = resource.getType();
    }
}
