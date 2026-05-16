package com.flowaid.server.compiler.interfaces.dto;

import com.flowaid.server.compiler.domain.model.GenerateResult;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "代码生成结果")
public class GenerateResultDto {

    @Schema(description = "是否成功")
    private boolean success;

    @Schema(description = "消息", example = "OK")
    private String message;

    @Schema(description = "生成的文件列表")
    private List<GeneratedFileDto> files;

    public static GenerateResultDto from(GenerateResult result) {
        return new GenerateResultDto(
                result.success(),
                result.message(),
                result.files().stream().map(GeneratedFileDto::from).toList()
        );
    }
}
