package com.flowaid.core.engine;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 生成计划（工单集合）
 * 它是编译器后端的最终产出，也是宿主并行执行 IO 的唯一依据
 */
public record GenerationPlan(
    List<FileTask> tasks
) {
    /**
     * 单个生成任务
     */
    public record FileTask(
        String fileId,
        String fileName,
        String moduleName,
        FileType type
    ) {}

    /**
     * 语义类型标签
     * 宿主可以根据标签自定义存储策略，例如：
     * ENTITY -> "src/main/java/domain/model"
     * CONTROLLER -> "src/main/java/web/api"
     */
    public enum FileType {
        ENTITY,
        MAPPER_JAVA,
        MAPPER_XML,
        SERVICE_INTERFACE,
        SERVICE_IMPLEMENTATION,
        CONTROLLER,
        ENUM,
        DTO_REQUEST,
        DTO_RESPONSE,
        UTIL
    }

    public Optional<FileTask> findByFileId(String fileId) {
        return tasks.stream()
                .filter(t -> t.fileId().equals(fileId))
                .findFirst();
    }

    public Map<FileType, List<FileTask>> groupByType() {
        return tasks.stream()
                .collect(Collectors.groupingBy(FileTask::type));
    }

    public Map<String, List<FileTask>> groupByModule() {
        return tasks.stream()
                .collect(Collectors.groupingBy(FileTask::moduleName));
    }
}