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
@RequestMapping("/files")
@RequiredArgsConstructor
@Tag(name = "文件系统", description = "文件系统 REST API")
public class FileSystemController {



}
