package com.flowaid.server.versioning.interfaces.controller;

import com.flowaid.server.versioning.application.service.VersioningAppService;
import com.flowaid.server.versioning.domain.model.VersionConflictException;
import com.flowaid.server.versioning.interfaces.dto.VersionChainDto;
import com.flowaid.server.versioning.interfaces.dto.WriteContentRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;

@RestController
@RequestMapping("/versioning")
@RequiredArgsConstructor
@Tag(name = "版本管理", description = "文件版本管理与冲突检测 API")
public class VersioningController {

    private final VersioningAppService versioningAppService;

    @Operation(
        summary = "读取文件内容",
        description = "读取文件的最新版本内容，返回原始字节流。响应头 X-Version-Id 包含当前版本 ID，客户端应在后续写入时将其作为 baseVersionId 传入。"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "成功读取文件内容"
        ),
        @ApiResponse(responseCode = "404", description = "文件不存在")
    })
    @GetMapping("/files/content/{*path}")
    public ResponseEntity<byte[]> readContent(
        @Parameter(description = "文件路径", example = "modules/order/entities/Order.fld")
        @PathVariable String path
    ) {
        path = normalizePath(path);
        byte[] content = versioningAppService.readContent(path);
        String versionId = versioningAppService.getCurrentHeadVersionId(path);
        return ResponseEntity.ok()
                .header("X-Version-Id", versionId)
                .body(content);
    }

    @Operation(
        summary = "写入文件内容",
        description = "写入文件内容，携带 baseVersionId 进行冲突检测。content 字段为 Base64 编码的文件内容。"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "写入成功"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "版本冲突：baseVersionId 不是最新版本"
        )
    })
    @PostMapping("/files/content/{*path}")
    public void writeContent(
        @Parameter(description = "文件路径", example = "modules/order/entities/Order.fld")
        @PathVariable String path,

        @Valid @RequestBody WriteContentRequest request
    ) {
        path = normalizePath(path);
        byte[] decodedContent = Base64.getDecoder().decode(request.getContent());
        versioningAppService.writeContent(path, decodedContent, request.getBaseVersionId());
    }

    @Operation(
        summary = "获取版本历史",
        description = "获取文件的版本历史列表，按版本号降序排列，支持分页"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "成功获取版本历史",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = VersionChainDto.class)
            )
        ),
        @ApiResponse(responseCode = "404", description = "文件不存在")
    })
    @GetMapping("/files/versions/{*path}")
    public VersionChainDto listVersions(
        @Parameter(description = "文件路径", example = "modules/order/entities/Order.fld")
        @PathVariable String path,

        @Parameter(description = "页码（从 1 开始）")
        @RequestParam(defaultValue = "1") int page,

        @Parameter(description = "每页数量")
        @RequestParam(defaultValue = "20") int size
    ) {
        path = normalizePath(path);
        return versioningAppService.getVersionHistory(path, page, size);
    }

    private static String normalizePath(String path) {
        if (path != null && path.startsWith("/")) {
            return path.substring(1);
        }
        return path;
    }

    @ExceptionHandler(VersionConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ProblemDetail handleVersionConflict(VersionConflictException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.CONFLICT);
        problem.setTitle("版本冲突");
        problem.setDetail(ex.getMessage());
        problem.setProperty("path", ex.getPath());
        problem.setProperty("baseVersionId", ex.getExpectedBaseVersionId());
        problem.setProperty("headVersionId", ex.getActualHeadVersionId());
        return problem;
    }
}
