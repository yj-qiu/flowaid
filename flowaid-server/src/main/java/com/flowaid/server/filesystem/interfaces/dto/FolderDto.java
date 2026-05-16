package com.flowaid.server.filesystem.interfaces.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.modulith.NamedInterface;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "文件夹响应")
public class FolderDto {

    @Schema(description = "文件夹ID", example = "123456789")
    private Long id;

    @Schema(description = "文件夹路径", example = "/docs")
    private String path;

    @Schema(description = "父文件夹ID", example = "111222333")
    private Long parentId;

    @Schema(description = "子资源列表")
    private List<ResourceItemDto> children;
}
