package com.flowaid.server.filesystem.interfaces.dto;

import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "资源项（文件或文件夹）")
public class ResourceItemDto {

    @Schema(description = "资源名称", example = "document.txt")
    private String name;

    @Schema(description = "资源类型：FILE-文件，DIRECTORY-目录", example = "FILE")
    private ResourceType type;

    @Schema(description = "资源路径", example = "/docs/document.txt")
    private String path;

    @Schema(description = "资源ID", example = "123456789")
    private Long id;
}
