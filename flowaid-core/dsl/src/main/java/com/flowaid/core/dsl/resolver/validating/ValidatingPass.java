package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;

import java.util.List;

/**
 * 语义校验 Pass 接口。
 *
 * <h2>职责</h2>
 * <ul>
 *   <li>遍历已解析的 Node 树</li>
 *   <li>触发各类校验事件</li>
 *   <li>收集校验产生的诊断信息</li>
 * </ul>
 *
 * <h2>使用示例</h2>
 * <pre>
 *     ValidatingPass pass = ValidatingPass.create(context);
 *     pass.validate();
 *     List&lt;Diagnostic&gt; diagnostics = pass.getDiagnostics();
 * </pre>
 */
public interface ValidatingPass {

    /**
     * 执行所有校验
     */
    void validate();

    /**
     * 获取校验产生的诊断信息
     */
    List<Diagnostic> getDiagnostics();

    /**
     * 创建校验 Pass 实例
     */
    static ValidatingPass create(ModuleContext context) {
        return new DefaultValidatingPass(context);
    }
}