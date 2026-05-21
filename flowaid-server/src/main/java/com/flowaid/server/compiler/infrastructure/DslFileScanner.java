package com.flowaid.server.compiler.infrastructure;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.versioning.application.service.VersioningAppService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class DslFileScanner {

    private static final String MODULES_FOLDER = "modules";

    private final FileSystemService fileSystemService;
    private final VersioningAppService versioningAppService;

    public List<FileMeta> scanModules() {
        List<FileMeta> files = new ArrayList<>();
        try (var moduleStream = fileSystemService.list(MODULES_FOLDER)) {
            moduleStream.filter(item -> item.getType() == ResourceType.DIRECTORY)
                    .flatMap(moduleDir -> {
                        String moduleName = moduleDir.getName();
                        return fileSystemService.walk(moduleDir.getPath())
                                .filter(item -> item.getType() == ResourceType.FILE)
                                .filter(item -> {
                                    String name = item.getName();
                                    return name.endsWith(".fld") || name.endsWith(".module");
                                })
                                .map(file -> new FileMeta(moduleName, file.getName(), file.getPath()));
                    })
                    .forEach(files::add);
        }
        return files;
    }

    public Map<FileMeta, String> readContents(List<FileMeta> files) {
        Map<FileMeta, String> contents = new HashMap<>();
        for (FileMeta meta : files) {
            try {
                byte[] content = versioningAppService.readContent(meta.relativePath());
                contents.put(meta, new String(content, StandardCharsets.UTF_8));
            } catch (Exception e) {
                log.warn("读取文件失败，跳过: {} - {}", meta.relativePath(), e.getMessage());
            }
        }
        return contents;
    }
}
