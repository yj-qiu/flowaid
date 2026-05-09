package com.flowaid.core.engine;

/**
 * 语义类型标签
 * 宿主可以根据标签自定义存储策略，例如：
 * ENTITY -> "src/main/java/domain/model"
 * CONTROLLER -> "src/main/java/web/api"
 */
public enum FileType {
    ENTITY,
    MAPPER,
    MAPPER_XML,
    SERVICE,
    SERVICE_IMPL,
    CONTROLLER,
    ENUM,
    REQUEST,
    RESPONSE,
    UTIL,
    COMPONENT,
    PROVIDED
}