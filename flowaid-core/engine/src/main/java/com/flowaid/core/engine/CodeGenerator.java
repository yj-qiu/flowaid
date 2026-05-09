package com.flowaid.core.engine;

/**
 * 代码生成器接口
 *
 * <h2>运作流程</h2>
 *
 * <pre>
 * ┌─────────────────────────────────────────────────────────────────┐
 * │                         调用方（宿主）                            │
 * └─────────────────────────────────────────────────────────────────┘
 *                                │
 *                                ▼
 * ┌─────────────────────────────────────────────────────────────────┐
 * │  1. plan()                                                      │
 * │     - 分析 ModuleContext                                         │
 * │     - 返回 GenerationPlan（包含所有 FileTask）                     │
 * │     - 宿主可以遍历 tasks，查看要生成哪些文件                         │
 * └─────────────────────────────────────────────────────────────────┘
 *                                │
 *                                ▼
 * ┌─────────────────────────────────────────────────────────────────┐
 * │  2. generate(fileId) × N                                        │
 * │     - 根据 fileId 生成对应文件的字节流                              │
 * │     - 内部调用 Adapter → Template → Renderer                     │
 * │     - 可并行执行，互不依赖                                         │
 * └─────────────────────────────────────────────────────────────────┘
 * </pre>
 *
 * <h2>GenerationPlan 结构</h2>
 *
 * GenerationPlan 包含扁平的 FileTask 列表：
 * <pre>
 * FileTask:
 *   - fileId    : 唯一标识，用于调用 generate(fileId)
 *   - fileName  : 建议文件名，如 "OrderServiceImpl.java"
 *   - moduleName: 模块名，如 "order"
 *   - type      : 语义标签，如 ENTITY, SERVICE, CONTROLLER
 * </pre>
 *
 * <h2>宿主使用示例</h2>
 *
 * <pre>
 * CodeGenerator generator = new FreeMakerCodeGenerator(moduleContext, provider, config);
 * GenerationPlan plan = generator.plan();
 *
 * // 并行生成所有文件
 * plan.tasks().parallelStream().forEach(task -> {
 *     byte[] content = generator.generate(task.fileId());
 *     Path path = resolvePath(task.moduleName(), task.type(), task.fileName());
 *     Files.write(path, content);
 * });
 * </pre>
 *
 * <h2>职责划分</h2>
 *
 * <ul>
 *   <li><b>后端（CodeGenerator）</b>：负责生成内容，不关心路径和 IO</li>
 *   <li><b>宿主</b>：负责路径映射、并行 IO、文件写入</li>
 * </ul>
 *
 * @see GenerationPlan
 * @see GenerationPlan.FileTask
 * @see GenerationPlan.FileType
 */
public interface CodeGenerator {

    /**
     * 生成代码计划
     *
     * @return 包含所有待生成文件的计划
     */
    GenerationPlan plan();

    /**
     * 根据 fileId 生成对应文件
     *
     * @param fileId FileTask 的唯一标识
     * @return 文件内容的字节数组
     */
    byte[] generate(String fileId);
}