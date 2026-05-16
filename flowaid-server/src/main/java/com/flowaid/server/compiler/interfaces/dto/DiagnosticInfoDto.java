package com.flowaid.server.compiler.interfaces.dto;

import com.flowaid.server.compiler.domain.model.DiagnosticInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "诊断信息")
public class DiagnosticInfoDto {

    @Schema(description = "级别：ERROR / WARNING", example = "ERROR")
    private String level;

    @Schema(description = "诊断消息", example = "未找到引用的服务 UserService")
    private String message;

    @Schema(description = "来源文件路径", example = "order/OrderService.fld")
    private String source;

    @Schema(description = "行号", example = "10")
    private int line;

    @Schema(description = "列号", example = "5")
    private int column;

    public static DiagnosticInfoDto from(DiagnosticInfo info) {
        return new DiagnosticInfoDto(info.level(), info.message(), info.source(), info.line(), info.column());
    }
}
