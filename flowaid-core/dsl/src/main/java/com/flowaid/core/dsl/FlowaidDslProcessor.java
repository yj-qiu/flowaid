package com.flowaid.core.dsl;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.discovering.DiscoveringPass;
import com.flowaid.core.dsl.indexing.IndexingPass;
import com.flowaid.core.dsl.linking.LinkingPass;
import com.flowaid.core.dsl.validating.ValidatingPass;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.*;

/**
 * DSL 处理器主入口，整合 4-Pass 流水线。
 *
 * <h2>处理流程</h2>
 * <pre>
 *     输入: List&lt;FileMeta&gt; allFiles, Map&lt;FileMeta, String&gt; fileContents
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 1. DiscoveringPass      │  ANTLR4 解析 → AST → Node 树
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 2. IndexingPass         │  将文件注册到 ModuleContext
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 3. LinkingPass          │  解析 Reference，建立节点间连接
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 4. ValidatingPass       │  语义校验
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *            ModuleContext
 * </pre>
 */
public class FlowaidDslProcessor implements DslProcessor {

    /**
     * 处理入口
     *
     * <h2>4-Pass Pipeline</h2>
     * <ol>
     *   <li>DiscoveringPass - 遍历 AST，创建 Node 树</li>
     *   <li>IndexingPass - 将定义注册到 ModuleContext 符号表</li>
     *   <li>LinkingPass - 解析 Reference，建立节点间连接</li>
     *   <li>ValidatingPass - 语义校验</li>
     * </ol>
     *
     * @param allFiles 所有 DSL 文件的元信息
     * @param fileContents 文件元信息到文件内容的映射
     * @return 包含所有已解析模块的 ModuleContext
     * @throws CompilationException 如果编译过程中出现无法恢复的错误
     */
    @Override
    public ModuleContext process(List<FileMeta> allFiles, Map<FileMeta, String> fileContents) throws CompilationException {
        if (allFiles == null || allFiles.isEmpty()) {
            throw new CompilationException("No DSL files provided");
        }

        if (fileContents == null || fileContents.isEmpty()) {
            throw new CompilationException("No file contents provided");
        }

        // ========================================
        // 初始化上下文
        // ========================================
        ModuleContext context = new ModuleContext();
        context.setAllFiles(allFiles);

        // ========================================
        // Pass 1: DiscoveringPass
        // 遍历 AST，创建 Node 树
        // ========================================
        Map<FileMeta, Node> fileToNode = parseFiles(allFiles, fileContents);

        // ========================================
        // Pass 2: IndexingPass
        // 将定义注册到 ModuleContext 符号表
        // ========================================
        IndexingPass indexingPass = IndexingPass.create(context);
        for (FileMeta meta : allFiles) {
            Node node = fileToNode.get(meta);
            if (node != null) {
                indexingPass.index(node, meta.moduleName());
            }
        }

        // ========================================
        // Pass 3: LinkingPass
        // 解析 Reference，建立节点间连接
        // ========================================
        LinkingPass linkingPass = LinkingPass.create(context);
        for (Map.Entry<FileMeta, Node> entry : fileToNode.entrySet()) {
            linkingPass.link(entry.getValue(), entry.getKey());
        }

        // ========================================
        // Pass 4: ValidatingPass
        // 语义校验
        // ========================================
        ValidatingPass validatingPass = ValidatingPass.create(context);
        validatingPass.validate();
        List<Diagnostic> validationDiagnostics = validatingPass.getDiagnostics();

        // ========================================
        // 错误收集与汇总
        // 所有诊断信息（WARNING 和 ERROR）都存入 ModuleContext
        // 仅 ERROR 级别会导致编译失败
        // ========================================
        List<Diagnostic> allDiagnostics = collectAllDiagnostics(fileToNode.values());
        allDiagnostics.addAll(validationDiagnostics);
        context.addDiagnostics(allDiagnostics);

        List<Diagnostic> errors = allDiagnostics.stream()
                .filter(Diagnostic::isError)
                .toList();
        if (!errors.isEmpty()) {
            throw new CompilationException("DSL compilation failed", errors);
        }

        return context;
    }

    private Map<FileMeta, Node> parseFiles(List<FileMeta> allFiles, Map<FileMeta, String> fileContents) {
        Map<FileMeta, Node> result = new HashMap<>();

        for (FileMeta meta : allFiles) {
            String content = fileContents.get(meta);
            if (content == null) {
                continue;
            }
            Node node = parseContent(meta, content);
            if (node != null) {
                result.put(meta, node);
            }
        }

        return result;
    }

    private Node parseContent(FileMeta meta, String content) {
        try {
            ParseTree tree = antlrParseTree(meta, content);

            DiscoveringPass discovery = new DiscoveringPass(meta);
            Node root = discovery.visit(tree);

            for (Diagnostic error : discovery.getErrors()) {
                root.addError(error.message());
            }

            return root;
        } catch (RuntimeException e) {
            throw new CompilationException("Failed to parse file: " + meta.relativePath(), e);
        }
    }

    private ParseTree antlrParseTree(FileMeta meta, String content) {
        CharStream charStream = CharStreams.fromString(content, meta.relativePath());

        FlowaidDSLLexer lexer = new FlowaidDSLLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        FlowaidDSLParser parser = new FlowaidDSLParser(tokens);
        ParseTree tree = parser.flowaidFile();

        if (parser.getNumberOfSyntaxErrors() > 0) {
            throw new CompilationException("Syntax errors in: " + meta.relativePath());
        }

        return tree;
    };

    /**
     * 收集所有节点树中的诊断信息（WARNING 和 ERROR）。
     */
    private List<Diagnostic> collectAllDiagnostics(Collection<Node> roots) {
        List<Diagnostic> diagnostics = new ArrayList<>();
        for (Node root : roots) {
            collectDiagnosticsRecursive(root, diagnostics);
        }
        return diagnostics;
    }

    /**
     * 递归收集节点及其子树的所有诊断信息。
     */
    private void collectDiagnosticsRecursive(Node node, List<Diagnostic> diagnostics) {
        if (node == null) return;

        diagnostics.addAll(node.diagnostics());

        for (Node child : node.children()) {
            collectDiagnosticsRecursive(child, diagnostics);
        }
    }
}