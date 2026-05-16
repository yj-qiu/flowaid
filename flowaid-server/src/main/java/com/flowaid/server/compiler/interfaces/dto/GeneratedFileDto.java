package com.flowaid.server.compiler.interfaces.dto;

import com.flowaid.server.compiler.domain.model.GeneratedFile;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Base64;

@Data
@AllArgsConstructor
@Schema(description = "生成的文件")
public class GeneratedFileDto {

    @Schema(description = "文件ID")
    private String fileId;

    @Schema(description = "文件名", example = "UserController.java")
    private String fileName;

    @Schema(description = "所属模块", example = "order")
    private String moduleName;

    @Schema(description = "类型", example = "controller")
    private String type;

    @Schema(description = "文件内容（Base64 编码）")
    private String content;

    @Schema(description = "相对路径", example = "order/UserController.java")
    private String relativePath;

    public static GeneratedFileDto from(GeneratedFile file) {
        return new GeneratedFileDto(
                file.fileId(),
                file.fileName(),
                file.moduleName(),
                file.type(),
                Base64.getEncoder().encodeToString(file.content()),
                file.relativePath()
        );
    }
}
