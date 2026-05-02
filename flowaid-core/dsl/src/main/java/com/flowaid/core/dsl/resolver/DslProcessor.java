package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.context.ModuleContext;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

/**
 * DSL 核心处理接口，解耦解析逻辑与渲染引擎。
 *
 * 职责：
 * 1. 隐藏复杂的 3-Pass 内部细节
 * 2. 暴露"输入 DSL，输出语义化模型"的契约
 * 3. engine 模块只需关心 ModuleContext 提供的查询接口
 *
 * 设计原则：
 * - 单一职责：只负责解析和链接，不负责代码生成
 * - 异常透明：编译错误通过 DslCompilationException 传递
 */
public interface DslProcessor {

    /**
     * 从 .flowaid 工作目录解析所有模块。
     *
     * 自动扫描 .flowaid/modules/ 下的所有子文件夹，
     * 每个子文件夹中包含的 .module 文件作为独立模块入口进行解析。
     *
     * <pre>
     *     .flowaid/
     *     ├── config.yaml
     *     └── modules/
     *         ├── order/
     *         │   ├── order.module    ← 模块入口
     *         │   ├── services/
     *         │   │   └── *.fld
     *         │   └── entities/
     *         │       └── *.fld
     *         └── another_module/
     *             └── ...
     * </pre>
     *
     * @param flowaidDir .flowaid 工作目录的路径
     * @return 包含所有已解析模块的 ModuleContext
     * @throws DslCompilationException 如果编译过程中出现无法恢复的错误
     */
    ModuleContext process(Path flowaidDir) throws DslCompilationException;

    /**
     * 从多个模块文件解析（测试用）。
     *
     * @param moduleFiles 模块文件列表
     * @return 包含所有已解析文件的 ModuleContext
     * @throws DslCompilationException 如果编译过程中出现无法恢复的错误
     */
    ModuleContext process(List<File> moduleFiles) throws DslCompilationException;

    /**
     * 从单个模块文件解析（测试用）。
     *
     * @param moduleFile 模块文件
     * @return 包含所有已解析文件的 ModuleContext
     * @throws DslCompilationException 如果编译过程中出现无法恢复的错误
     */
    ModuleContext process(File moduleFile) throws DslCompilationException;
}
