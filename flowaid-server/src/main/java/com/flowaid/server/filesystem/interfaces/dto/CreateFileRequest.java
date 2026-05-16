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
@Schema(description = "创建文件请求")
public class CreateFileRequest {

    @NotBlank(message = "文件路径不能为空")
    @Schema(description = "文件路径", example = "/docs/new_file.txt", requiredMode = Schema.RequiredMode.REQUIRED)
    private String path;
}
