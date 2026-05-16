package com.flowaid.server.compiler.domain.service;

import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;

import java.util.List;
import java.util.Map;

public interface CompilerService {

    /**
     * 扫描modules文件夹并编译文件
     * @return 编译结果聚合根
     */
    CompileResult compile();

    /**
     * 生成计划
     * @return 生成计划聚合根
     */
    GenerationPlanResult plan();

    /**
     * 计划并生成全部代码
     * @return 生成结果聚合根
     */
    GenerateResult generate();

    /**
     * 生成指定文件
     * @param fileId 计划中的文件ID
     * @return 生成结果聚合根
     */
    GenerateResult generate(String fileId);
}