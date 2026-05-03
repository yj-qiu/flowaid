package com.flowaid.core.dsl.resolver.discovering;

import com.flowaid.core.dsl.antlr4.FlowaidDSLBaseVisitor;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.core.Node;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Discovering Pass 基类。
 *
 * <h2>3-Pass Pipeline</h2>
 * <ol>
 *   <li>Discovering Pass（当前）- Visitor 遍历 AST，创建节点树</li>
 *   <li>Indexing Pass - 遍历节点树，将定义注册到 ModuleContext 符号表</li>
 *   <li>Linking Pass - 遍历节点树，解析 Reference，建立连接</li>
 * </ol>
 *
 * <h2>Discovering Pass 职责</h2>
 * <ul>
 *   <li>从 AST 创建 Node 对象</li>
 *   <li>使用 Reference 封装所有引用（而非 String）</li>
 *   <li>收集位置信息（Range, filePath）</li>
 *   <li>不进行即时 Linking（由后续 LinkingPass 负责）</li>
 * </ul>
 *
 * <h2>设计原则</h2>
 * <ul>
 *   <li>非中断式：遇到错误记录到 Node.diagnostics()，不抛异常</li>
 *   <li>延迟 Linking：Reference.target 在 LinkingPass 时才被设置</li>
 * </ul>
 *
 * @param <R> 返回类型（如 FlowaidFile）
 */
public abstract class BaseDiscoveringPass<R extends Node> extends FlowaidDSLBaseVisitor<R> {

    protected final Path sourceFile;
    private final List<Diagnostic> errors = new ArrayList<>();

    protected BaseDiscoveringPass(Path sourceFile) {
        this.sourceFile = sourceFile;
    }

    /**
     * 添加错误信息（从 ParserRuleContext 获取位置）
     */
    protected void addError(ParserRuleContext ctx, String message) {
        if (ctx != null) {
            errors.add(Diagnostic.error(message, createRange(ctx), sourceFile.getFileName().toString()));
        }
    }

    /**
     * 添加错误信息（从 TerminalNode 获取位置）
     */
    protected void addError(TerminalNode node, String message) {
        if (node != null) {
            errors.add(Diagnostic.error(message, createRange(node), sourceFile.getFileName().toString()));
        }
    }

    /**
     * 添加错误信息（使用指定 Range）
     */
    protected void addError(Range range, String message) {
        errors.add(Diagnostic.error(message, range, sourceFile.getFileName().toString()));
    }

    /**
     * 获取已收集的错误
     */
    public List<Diagnostic> getErrors() {
        return new ArrayList<>(errors);
    }

    /**
     * 清空错误（每个文件解析完成后调用）
     */
    public void clearErrors() {
        errors.clear();
    }

    /**
     * 检测重复定义，如果发现重复则添加错误
     * @param alreadySet 当前是否已设置
     * @param propertyName 属性名称
     * @param ctx 解析上下文（用于获取错误位置）
     * @return 是否是重复定义
     */
    protected boolean checkDuplicate(boolean alreadySet, String propertyName, ParserRuleContext ctx) {
        if (alreadySet) {
            addError(ctx, "Duplicate " + propertyName + " definition");
            return true;
        }
        return false;
    }

    /**
     * 从解析上下文创建 Range
     */
    protected Range createRange(ParserRuleContext ctx) {
        if (ctx == null) {
            return null;
        }
        return new Range(
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 从 TerminalNode 创建 Range
     */
    protected Range createRange(TerminalNode terminalNode) {
        if (terminalNode == null) {
            return null;
        }
        return new Range(
                terminalNode.getSymbol().getLine(),
                terminalNode.getSymbol().getCharPositionInLine()
        );
    }

    /**
     * 创建单段引用（用于单段路径如 "UserEntity"）
     */
    protected <T extends Node> Reference<T> createSingleReference(String text, ParserRuleContext ctx, Class<T> expectedType) {
        Range range = createRange(ctx);
        if (text == null || text.isEmpty()) {
            return null;
        }
        return Reference.single(text, sourceFile, range, expectedType);
    }

    /**
     * 创建单段引用（用于单段路径如 "UserEntity"，从 TerminalNode 获取位置）
     */
    protected <T extends Node> Reference<T> createSingleReference(String text, TerminalNode terminalNode, Class<T> expectedType) {
        Range range = createRange(terminalNode);
        if (text == null || text.isEmpty()) {
            return null;
        }
        return Reference.single(text, sourceFile, range, expectedType);
    }

    /**
     * 创建两段引用（用于两段路径如 "module.Entity"）
     */
    protected <T extends Node> Reference<T> createTwoSegmentReference(String text, ParserRuleContext ctx, Class<T> expectedType) {
        Range range = createRange(ctx);
        if (text == null || text.isEmpty()) {
            return null;
        }
        return Reference.twoSegment(text, sourceFile, range, expectedType);
    }

    /**
     * 创建两段引用（用于两段路径如 "module.Entity"，从 TerminalNode 获取位置）
     */
    protected <T extends Node> Reference<T> createTwoSegmentReference(String text, TerminalNode terminalNode, Class<T> expectedType) {
        Range range = createRange(terminalNode);
        if (text == null || text.isEmpty()) {
            return null;
        }
        return Reference.twoSegment(text, sourceFile, range, expectedType);
    }

    /**
     * 创建两到三段引用（用于两到三段路径如 "module.service.Entity"）
     */
    protected <T extends Node> Reference<T> createTwoOrThreeSegmentReference(String text, ParserRuleContext ctx, Class<T> expectedType) {
        Range range = createRange(ctx);
        if (text == null || text.isEmpty()) {
            return null;
        }
        return Reference.twoOrThreeSegment(text, sourceFile, range, expectedType);
    }

    /**
     * 获取标识符文本
     */
    protected String getIdentifierText(TerminalNode identifier) {
        return identifier != null ? identifier.getText() : null;
    }

    /**
     * 检查是否为重复定义，设置错误到节点
     */
    protected <T> T checkDuplicate(T current, T existing, T newValue, String errorMsg) {
        if (current != null && existing != null) {
            return current;
        }
        return current != null ? current : (existing != null ? existing : newValue);
    }
}