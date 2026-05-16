package com.flowaid.server.compiler.interfaces.dto;

import com.flowaid.server.compiler.domain.model.GenerationPlanResult.PlanTask;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "生成计划任务项")
public class PlanTaskDto {

    @Schema(description = "文件ID")
    private String fileId;

    @Schema(description = "文件名", example = "UserController.java")
    private String fileName;

    @Schema(description = "所属模块", example = "order")
    private String moduleName;

    @Schema(description = "类型", example = "controller")
    private String type;

    @Schema(description = "相对路径", example = "order/UserController.java")
    private String relativePath;

    public static PlanTaskDto from(PlanTask task) {
        return new PlanTaskDto(task.fileId(), task.fileName(), task.moduleName(), task.type(), task.relativePath());
    }
}
