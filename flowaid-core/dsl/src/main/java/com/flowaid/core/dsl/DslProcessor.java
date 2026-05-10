package com.flowaid.core.dsl;

import com.flowaid.core.dsl.model.context.ModuleContext;

import java.util.List;
import java.util.Map;

public interface DslProcessor {

    /**
     * 从提供的文件元信息和文件内容解析所有模块。
     *
     * <h2>输入说明</h2>
     * <ul>
     *   <li>allFiles: 所有待处理的 DSL 文件元信息列表</li>
     *   <li>fileContents: 文件元信息到文件内容的映射</li>
     * </ul>
     *
     * <h2>返回</h2>
     * 包含所有已解析模块的 ModuleContext
     *
     * @param allFiles 所有 DSL 文件的元信息
     * @param fileContents 文件元信息到文件内容的映射
     * @return 包含所有已解析模块的 ModuleContext
     * @throws CompilationException 如果编译过程中出现无法恢复的错误
     */
    ModuleContext process(List<FileMeta> allFiles, Map<FileMeta, String> fileContents) throws CompilationException;
}