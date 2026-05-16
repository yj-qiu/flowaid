package com.flowaid.server.compiler.interfaces.dto;

import com.flowaid.server.compiler.domain.model.GenerationPlanResult;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "生成计划结果")
public class GenerationPlanResultDto {

    @Schema(description = "是否成功")
    private boolean success;

    @Schema(description = "消息", example = "OK")
    private String message;

    @Schema(description = "计划任务列表")
    private List<PlanTaskDto> tasks;

    public static GenerationPlanResultDto from(GenerationPlanResult result) {
        return new GenerationPlanResultDto(
                result.success(),
                result.message(),
                result.tasks().stream().map(PlanTaskDto::from).toList()
        );
    }
}
