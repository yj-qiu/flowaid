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
@Schema(description = "移动资源请求")
public class MoveRequest {

    @NotBlank(message = "新路径不能为空")
    @Schema(description = "目标路径", example = "/docs/new_document.txt", requiredMode = Schema.RequiredMode.REQUIRED)
    private String newPath;
}
