package com.flowaid.server.filesystem.interfaces.controller;

import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.Folder;
import com.flowaid.server.filesystem.domain.model.vo.ResourceRef;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.filesystem.interfaces.dto.*;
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
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
@Tag(name = "文件系统", description = "文件系统元数据操作 REST API")
public class FileSystemController {

    private final FileSystemService fileSystemService;

    @Operation(
        summary = "读取文件夹内容",
        description = "读取指定文件夹的内容和元数据，返回文件夹信息及其子资源列表"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "成功读取文件夹",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = FolderDto.class)
            )
        ),
        @ApiResponse(responseCode = "404", description = "文件夹不存在")
    })
    @GetMapping("/directories/{*path}")
    public FolderDto readDirectory(
        @Parameter(description = "文件夹路径", example = "/docs")
        @PathVariable String path
    ) {
        path = normalizePath(path);
        Folder folder = fileSystemService.readFolder(path);
        return toFolderDto(folder);
    }

    @Operation(
        summary = "创建文件夹",
        description = "在指定路径创建新文件夹，父文件夹必须存在"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "成功创建文件夹",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = FolderDto.class)
            )
        ),
        @ApiResponse(responseCode = "400", description = "文件夹已存在或父文件夹不存在"),
        @ApiResponse(responseCode = "409", description = "同名文件夹已存在")
    })
    @PostMapping("/directories")
    @ResponseStatus(HttpStatus.CREATED)
    public FolderDto createDirectory(
        @Valid
        @RequestBody CreateFolderRequest request
    ) {
        Folder folder = fileSystemService.createFolder(request.getPath());
        return toFolderDto(folder);
    }

    @Operation(
        summary = "删除文件夹",
        description = "删除指定的空文件夹，非空文件夹不允许删除"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "成功删除文件夹"),
        @ApiResponse(responseCode = "400", description = "文件夹不为空"),
        @ApiResponse(responseCode = "404", description = "文件夹不存在")
    })
    @DeleteMapping("/directories/{*path}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDirectory(
        @Parameter(description = "文件夹路径", example = "/docs/old_folder")
        @PathVariable String path
    ) {
        path = normalizePath(path);
        fileSystemService.deleteFolder(path);
    }

    @Operation(
        summary = "移动/重命名文件夹",
        description = "将文件夹移动到新路径或重命名，支持跨目录移动"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "成功移动文件夹"),
        @ApiResponse(responseCode = "400", description = "目标路径已存在或父目录不存在"),
        @ApiResponse(responseCode = "404", description = "源文件夹不存在")
    })
    @PatchMapping("/directories/{*oldPath}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void moveDirectory(
        @Parameter(description = "原文件夹路径", example = "/docs/old_folder")
        @PathVariable String oldPath,

        @Valid
        @RequestBody MoveRequest request
    ) {
        oldPath = normalizePath(oldPath);
        fileSystemService.moveFolder(oldPath, request.getNewPath());
    }

    @Operation(
        summary = "创建文件",
        description = "创建新文件记录（不写入内容），父文件夹必须存在"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "成功创建文件",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ResourceItemDto.class)
            )
        ),
        @ApiResponse(responseCode = "400", description = "文件已存在或父文件夹不存在"),
        @ApiResponse(responseCode = "409", description = "同名文件已存在")
    })
    @PostMapping("/files")
    @ResponseStatus(HttpStatus.CREATED)
    public ResourceItemDto createFile(
        @Valid
        @RequestBody CreateFileRequest request
    ) {
        var file = fileSystemService.createFile(request.getPath());
        return toResourceItemDto(file.getId(), file.getPath(), file.getType());
    }

    @Operation(
        summary = "删除文件",
        description = "删除指定的文件记录及物理文件"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "成功删除文件"),
        @ApiResponse(responseCode = "404", description = "文件不存在")
    })
    @DeleteMapping("/files/{*path}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFile(
        @Parameter(description = "文件路径", example = "/docs/old_file.txt")
        @PathVariable String path
    ) {
        path = normalizePath(path);
        fileSystemService.deleteFile(path);
    }

    @Operation(
        summary = "移动/重命名文件",
        description = "将文件移动到新路径或重命名，支持跨目录移动"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "成功移动文件"),
        @ApiResponse(responseCode = "400", description = "目标路径已存在或父目录不存在"),
        @ApiResponse(responseCode = "404", description = "源文件不存在")
    })
    @PatchMapping("/files/{*oldPath}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void moveFile(
        @Parameter(description = "原文件路径", example = "/docs/old_file.txt")
        @PathVariable String oldPath,

        @Valid
        @RequestBody MoveRequest request
    ) {
        oldPath = normalizePath(oldPath);
        String newPath = normalizePath(request.getNewPath());
        fileSystemService.moveFile(oldPath, newPath);
    }

    private static String normalizePath(String path) {
        if (path != null && path.startsWith("/")) {
            return path.substring(1);
        }
        return path;
    }

    private FolderDto toFolderDto(Folder folder) {
        List<ResourceItemDto> children = folder.listChildren().stream()
            .map(ref -> toResourceItemDto(null, buildChildPath(folder.getPath(), ref.name()), ref.type()))
            .toList();

        return new FolderDto(
            folder.getId(),
            folder.getPath(),
            folder.getParentId(),
            children
        );
    }

    private static String buildChildPath(String parentPath, String childName) {
        if (parentPath == null || parentPath.isEmpty()) {
            return childName;
        }
        return parentPath + "/" + childName;
    }

    private ResourceItemDto toResourceItemDto(ResourceRef ref) {
        return toResourceItemDto(null, null, ref.type());
    }

    private ResourceItemDto toResourceItemDto(Long id, String path, ResourceType type) {
        String name = path != null ? extractNameFromPath(path) : null;
        return new ResourceItemDto(name, type, path, id);
    }

    private String extractNameFromPath(String path) {
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash >= 0 && lastSlash < path.length() - 1) {
            return path.substring(lastSlash + 1);
        }
        return path;
    }
}
