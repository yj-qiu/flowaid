package com.flowaid.server.filesystem.interfaces.controller;

import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.ResourceRef;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文件系统 REST API（外部入口）
 *
 * <p><strong>其他模块禁止注入此 Controller。</strong>
 * 如需使用文件系统能力，请注入 {@link FileSystemService}。
 *
 * <p><strong>CQRS 分离：</strong>
 * <ul>
 *   <li>Query（GET）：同步执行，直接返回结果</li>
 *   <li>Command（PUT/DELETE/POST）：异步执行，通过事件驱动</li>
 * </ul>
 *
 * @see FileSystemService
 */
@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
@Tag(name = "文件系统", description = "文件系统 REST API")
public class FileSystemController {

    private final FileSystemService fileSystemService;

    @Operation(summary = "列举根目录", description = "列举根目录下的文件和文件夹（Query，同步）")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "成功")
    })
    @GetMapping
    public ResponseEntity<List<ResourceRef>> listRoot() {
        return ResponseEntity.ok(fileSystemService.listChildren(""));
    }

    @Operation(summary = "获取资源信息", description = "获取指定路径的资源信息（Query，同步）")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "成功"),
            @ApiResponse(responseCode = "404", description = "资源不存在")
    })
    @GetMapping("/{*path}")
    public ResponseEntity<Resource> getResource(
            @Parameter(description = "资源相对路径")
            @PathVariable String path) {
        return fileSystemService.getResource(path)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "列举子资源", description = "列举指定目录下的文件和文件夹（Query，同步）")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "成功")
    })
    @GetMapping("/children/{*path}")
    public ResponseEntity<List<ResourceRef>> listChildren(
            @Parameter(description = "目录相对路径")
            @PathVariable String path) {
        return ResponseEntity.ok(fileSystemService.listChildren(path));
    }

    @Operation(summary = "读取文件内容", description = "读取文件内容（Query，同步）")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "成功"),
            @ApiResponse(responseCode = "404", description = "文件不存在")
    })
    @GetMapping("/content/{*path}")
    public ResponseEntity<byte[]> readContent(
            @Parameter(description = "文件相对路径")
            @PathVariable String path) {
        if (!fileSystemService.exists(path)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fileSystemService.readContent(path));
    }

    @Operation(summary = "创建或更新文件", description = "创建或更新文件（Command，异步）")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "已接受，请求正在异步处理")
    })
    @PutMapping("/{*path}")
    public ResponseEntity<Void> saveContent(
            @Parameter(description = "文件相对路径")
            @PathVariable String path,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "文件内容",
                    content = @Content(mediaType = "application/octet-stream"))
            @RequestBody byte[] content) {
        fileSystemService.saveContent(path, content);
        return ResponseEntity.accepted().build();
    }

    @Operation(summary = "删除资源", description = "删除文件或目录（Command，异步）")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "已接受，请求正在异步处理"),
            @ApiResponse(responseCode = "404", description = "资源不存在")
    })
    @DeleteMapping("/{*path}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "资源相对路径")
            @PathVariable String path) {
        if (!fileSystemService.exists(path)) {
            return ResponseEntity.notFound().build();
        }
        fileSystemService.delete(path);
        return ResponseEntity.accepted().build();
    }

    @Operation(summary = "创建目录", description = "创建目录（Command，异步）")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "已接受，请求正在异步处理")
    })
    @PostMapping("/directories/{*path}")
    public ResponseEntity<Void> createDirectory(
            @Parameter(description = "目录相对路径")
            @PathVariable String path) {
        fileSystemService.createDirectory(path);
        return ResponseEntity.accepted().build();
    }
}
