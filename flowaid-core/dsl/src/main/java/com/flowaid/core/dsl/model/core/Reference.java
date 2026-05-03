package com.flowaid.core.dsl.model.core;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

/**
 * 引用封装类，用于表示对其他节点的引用。
 *
 * <h2>设计模式：Lazy Resolution（延迟解析）</h2>
 * <ul>
 *   <li>解析态：Reference 创建后，target 为 null，仅包含原始文本和路径分段</li>
 *   <li>消解态：Linking Pass 后，target 被设置，引用被解析</li>
 * </ul>
 *
 * <h2>核心字段</h2>
 * <ul>
 *   <li>rawText：原始引用文本，如 "module.service.Entity"</li>
 *   <li>pathSegments：按 "." 分割的路径段</li>
 *   <li>target：解析后的目标节点（Linking Pass 时设置）</li>
 * </ul>
 *
 * @param <T> 引用的目标节点类型
 */
public class Reference<T extends Node> extends Node {

    private final String rawText;
    private final List<String> pathSegments;
    private final Class<T> expectedType;
    private T target;

    protected Reference(String rawText, Path sourceFile, Range sourceRange, List<String> pathSegments, Class<T> expectedType) {
        super(sourceRange, sourceFile);
        this.rawText = rawText;
        this.pathSegments = List.copyOf(pathSegments);
        this.expectedType = expectedType;
    }

    @Override
    public List<Node> children() {
        return Collections.emptyList();
    }

//    危险的API，可能导致段数不正确
//    /**
//     * 创建通用引用（任意路径段数量）
//     */
//    public static <T extends Node> Reference<T> of(String rawText, Path sourceFile, Range sourceRange) {
//        if (rawText.endsWith(".")) {
//            throw new IllegalArgumentException("Reference cannot end with '.': '" + rawText + "'");
//        }
//        List<String> segments = List.of(rawText.split("\\."));
//        return new Reference<>(rawText, sourceFile, sourceRange, segments);
//    }

    /**
     * 创建单段引用（如仅一个标识符）
     */
    public static <T extends Node> Reference<T> single(String rawText, Path sourceFile, Range sourceRange, Class<T> expectedType) {
        if (rawText.contains(".")) {
            throw new IllegalArgumentException("Expected single segment but got '.' in: '" + rawText + "'");
        }
        return new Reference<>(rawText, sourceFile, sourceRange, List.of(rawText), expectedType);
    }

    /**
     * 创建两段引用（如 "module.Entity"）
     */
    public static <T extends Node> Reference<T> twoSegment(String rawText, Path sourceFile, Range sourceRange, Class<T> expectedType) {
        if (rawText.endsWith(".")) {
            throw new IllegalArgumentException("Reference cannot end with '.': '" + rawText + "'");
        }
        List<String> segments = List.of(rawText.split("\\."));
        if (segments.size() != 2) {
            throw new IllegalArgumentException("Expected 2 segments but got " + segments.size() + " in '" + rawText + "'");
        }
        return new Reference<>(rawText, sourceFile, sourceRange, segments, expectedType);
    }

    /**
     * 创建两到三段引用（如 "module.service.Entity"）
     */
    public static <T extends Node> Reference<T> twoOrThreeSegment(String rawText, Path sourceFile, Range sourceRange, Class<T> expectedType) {
        if (rawText.endsWith(".")) {
            throw new IllegalArgumentException("Reference cannot end with '.': '" + rawText + "'");
        }
        List<String> segments = List.of(rawText.split("\\."));
        if (segments.size() < 2 || segments.size() > 3) {
            throw new IllegalArgumentException("Expected 2-3 segments but got " + segments.size() + " in '" + rawText + "'");
        }
        return new Reference<>(rawText, sourceFile, sourceRange, segments, expectedType);
    }

    /**
     * 获取原始引用文本
     */
    public String rawText() {
        return rawText;
    }

    /**
     * 获取路径段列表
     */
    public List<String> pathSegments() {
        return pathSegments;
    }

    /**
     * 获取解析后的目标节点
     */
    public T target() {
        return target;
    }

    /**
     * 检查引用是否已被解析
     */
    public boolean isResolved() {
        return target != null;
    }

    /**
     * 获取期望的类型
     */
    public Class<T> expectedType() {
        return expectedType;
    }

    /**
     * 解析引用到目标节点
     *
     * @param target 目标节点
     * @throws IllegalStateException 如果已被解析到不同目标
     */
    public void resolve(T target) {
        if (this.target != null && this.target != target) {
            addError("Reference '" + rawText + "' has already been resolved to a different target");
            return;
        }
        this.target = target;
    }

    /**
     * 如果尚未解析，则设置目标节点
     */
    public void resolveIfAbsent(T target) {
        if (this.target == null) {
            this.target = target;
        }
    }

    /**
     * 获取单段路径的第一个段（如果只有一个段）
     */
    public String getSingleSegment() {
        if (pathSegments.size() == 1) {
            return pathSegments.get(0);
        }
        return null;
    }

    /**
     * 获取两段路径的完整形式（"segment1.segment2"）
     */
    public String getTwoSegmentPath() {
        if (pathSegments.size() == 2) {
            return pathSegments.get(0) + "." + pathSegments.get(1);
        }
        return null;
    }

    /**
     * 获取完整路径
     */
    public String getFullPath() {
        return String.join(".", pathSegments);
    }

    /**
     * 是否为单段引用
     */
    public boolean isSingleSegment() {
        return pathSegments.size() == 1;
    }

    /**
     * 是否为两段引用
     */
    public boolean isTwoSegment() {
        return pathSegments.size() == 2;
    }

    /**
     * 是否为三段引用
     */
    public boolean isThreeSegment() {
        return pathSegments.size() == 3;
    }

    @Override
    public String toString() {
        if (isResolved()) {
            return rawText + " -> " + target;
        }
        return rawText + " (unresolved)";
    }
}