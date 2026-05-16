<#-- provided/baseEntity.ftl -->
<#-- BaseEntity - 所有实体类的基类 -->
package ${data.basePackage}.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 实体类基类
 * 包含通用字段：主键、创建时间、更新时间、逻辑删除
 */
public class BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField("updated_at")
    private LocalDateTime updatedAt;

    @TableLogic
    private Boolean deleted;
}