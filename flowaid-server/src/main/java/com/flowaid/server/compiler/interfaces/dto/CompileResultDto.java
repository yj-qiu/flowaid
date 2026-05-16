package com.flowaid.server.compiler.interfaces.dto;

import com.flowaid.server.compiler.domain.model.CompileResult;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "编译结果")
public class CompileResultDto {

    @Schema(description = "是否编译成功")
    private boolean success;

    @Schema(description = "模块列表")
    private List<String> modules;

    @Schema(description = "服务列表")
    private List<String> services;

    @Schema(description = "控制器列表")
    private List<String> controllers;

    @Schema(description = "实体列表")
    private List<String> entities;

    @Schema(description = "枚举列表")
    private List<String> enums;

    @Schema(description = "工具类列表")
    private List<String> utils;

    @Schema(description = "组件列表")
    private List<String> components;

    @Schema(description = "诊断信息列表")
    private List<DiagnosticInfoDto> diagnostics;

    public static CompileResultDto from(CompileResult result) {
        return new CompileResultDto(
                result.success(),
                result.modules(),
                result.services(),
                result.controllers(),
                result.entities(),
                result.enums(),
                result.utils(),
                result.components(),
                result.diagnostics().stream().map(DiagnosticInfoDto::from).toList()
        );
    }
}
