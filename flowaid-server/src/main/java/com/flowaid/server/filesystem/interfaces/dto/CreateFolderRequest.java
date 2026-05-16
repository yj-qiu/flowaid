package com.flowaid.server.filesystem.interfaces.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.modulith.NamedInterface;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "创建文件夹请求")
public class CreateFolderRequest {

    @NotBlank(message = "文件夹路径不能为空")
    @Schema(description = "文件夹路径", example = "/docs/new_folder", requiredMode = Schema.RequiredMode.REQUIRED)
    private String path;
}
