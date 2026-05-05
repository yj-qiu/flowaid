package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import com.flowaid.core.dsl.resolver.discovering.DiscoveringPass;
import com.flowaid.core.dsl.resolver.indexing.IndexingPass;
import com.flowaid.core.dsl.resolver.linking.LinkingPass;
import com.flowaid.core.dsl.resolver.validating.ValidatingPass;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * DSL 处理器主入口，整合 4-Pass 流水线。
 *
 * <h2>处理流程</h2>
 * <pre>
 *     .flowaid/modules/{moduleName}/*
 *            │
 *            ▼
 *     ┌─────────────────────────┐
 *     │ 1. 扫描文件夹             │  根据父目录确定 moduleName，收集所有 DSL 文件
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 2. DiscoveringPass      │  ANTLR4 解析 → AST → Node 树
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 3. IndexingPass         │  已知 moduleName，注册到 ModuleContext
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 4. LinkingPass          │  解析 Reference，建立节点间连接
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 5. ValidatingPass       │  语义校验
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *              ModuleContext
 * </pre>
 *
 * <h2>文件与模块名的映射规则</h2>
 * <pre>
 *     .flowaid/modules/order/services/OrderService.fld
 *                                ↑
 *     父目录名 = moduleName = "order"
 *
 *     索引 key = moduleName + "." + 文件名（不含扩展名）
 *              = "order" + "." + "OrderService"
 *              = "order.OrderService"
 * </pre>
 *
 * <h2>使用示例</h2>
 * <pre>
 *     // 从 .flowaid 目录自动扫描所有模块
 *     DslProcessor processor = new FlowaidDslProcessor();
 *     ModuleContext context = processor.process(Path.of(".flowaid"));
 * </pre>
 */
public class FlowaidDslProcessor implements DslProcessor {

    private static final String MODULES_DIR = "modules";

    /**
     * 文件元信息：文件的归属模块
     */
    private record FileMeta(Path filePath, String moduleName) {
    }

    /**
     * 从 .flowaid 工作目录解析所有模块。
     */
    @Override
    public ModuleContext process(Path flowaidDir) throws DslCompilationException {
        Path modulesDir = flowaidDir.resolve(MODULES_DIR);

        if (!Files.exists(modulesDir)) {
            throw new DslCompilationException("Modules directory not found: " + modulesDir);
        }

        // 步骤1: 文件结构扫描，分别建立 module 文件和其他文件的映射
        FileMetas fileMetas = scanFiles(modulesDir);

        if (fileMetas.moduleFiles().isEmpty() && fileMetas.otherFiles().isEmpty()) {
            throw new DslCompilationException("No DSL files found in: " + modulesDir);
        }

        return processFiles(fileMetas.moduleFiles(), fileMetas.otherFiles());
    }

    /**
     * 扫描 modules 目录，建立文件与模块名的映射关系。
     *
     * <ul>
     *   <li>.flowaid/modules/{moduleName}/* 下的文件</li>
     *   <li>父目录名即为 moduleName</li>
     *   <li>索引 key = "moduleName.FileName"</li>
     * </ul>
     */
    private record FileMetas(List<FileMeta> moduleFiles, List<FileMeta> otherFiles) {
    }

    private FileMetas scanFiles(Path modulesDir) throws DslCompilationException {
        List<FileMeta> moduleFiles = new ArrayList<>();
        List<FileMeta> otherFiles = new ArrayList<>();

        try {
            Files.list(modulesDir)
                    .filter(Files::isDirectory)
                    .forEach(moduleDir -> {
                        String moduleName = moduleDir.getFileName().toString();
                        try {
                            Files.walk(moduleDir)
                                    .filter(Files::isRegularFile)
                                    .filter(p -> p.toString().endsWith(".fld") || p.toString().endsWith(".module"))
                                    .forEach(file -> {
                                        FileMeta meta = new FileMeta(file, moduleName);
                                        if (file.toString().endsWith(".module")) {
                                            moduleFiles.add(meta);
                                        } else {
                                            otherFiles.add(meta);
                                        }
                                    });
                        } catch (IOException e) {
                            throw new DslCompilationException("Failed to scan module directory: " + moduleDir);
                        }
                    });
        } catch (IOException e) {
            throw new DslCompilationException("Failed to scan modules directory: " + modulesDir);
        }

        return new FileMetas(moduleFiles, otherFiles);
    }

    /**
     * 处理收集到的所有 DSL 文件。
     */
    private ModuleContext processFiles(List<FileMeta> moduleFiles, List<FileMeta> otherFiles) throws DslCompilationException {
        // 步骤1: 建立空的上下文环境
        ModuleContext context = new ModuleContext();

        // 步骤2: DiscoveringPass - 解析每个文件为 Node 树
        Map<Path, Node> pathToNode = new HashMap<>();
        for (FileMeta meta : moduleFiles) {
            Node node = parseFile(meta.filePath);
            if (node != null) {
                pathToNode.put(meta.filePath, node);
            }
        }
        for (FileMeta meta : otherFiles) {
            Node node = parseFile(meta.filePath);
            if (node != null) {
                pathToNode.put(meta.filePath, node);
            }
        }

        // 步骤3: IndexingPass - 先处理 .module 文件建立模块作用域，再处理其他文件
        IndexingPass indexingPass = IndexingPass.create(context);
        for (FileMeta meta : moduleFiles) {
            Node node = pathToNode.get(meta.filePath);
            if (node != null) {
                indexingPass.index(node, meta.moduleName);
            }
        }
        for (FileMeta meta : otherFiles) {
            Node node = pathToNode.get(meta.filePath);
            if (node != null) {
                indexingPass.index(node, meta.moduleName);
            }
        }

        // 步骤4: LinkingPass - 引用链接
        LinkingPass linkingPass = LinkingPass.create(context);
        for (ModuleFile module : context.allModules().values()) {
            linkingPass.link(module);
            for (Node node : pathToNode.values()) {
                if (node instanceof ModuleFile) {
                    continue;
                }
                context.getGlobalSymbols().getChildScope(module.identifier()).ifPresent(moduleScope -> {
                    linkingPass.link(node, moduleScope);
                });
            }
        }

        // 步骤5: ValidatingPass - 语义校验
        ValidatingPass validationPass = ValidatingPass.create(context);
        validationPass.validate();
        List<Diagnostic> validationErrors = validationPass.getDiagnostics();

        // 步骤6: 收集所有错误
        List<Diagnostic> allErrors = collectAllErrors(pathToNode.values());
        allErrors.addAll(validationErrors);
        if (!allErrors.isEmpty()) {
            throw new DslCompilationException("DSL compilation failed", allErrors);
        }

        return context;
    }

    /**
     * 解析单个 DSL 文件为 Node 树。
     */
    private Node parseFile(Path filePath) {
        try {
            CharStream charStream = CharStreams.fromFileName(filePath.toString());

            FlowaidDSLLexer lexer = new FlowaidDSLLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            FlowaidDSLParser parser = new FlowaidDSLParser(tokens);
            ParseTree tree = parser.flowaidFile();

            if (parser.getNumberOfSyntaxErrors() > 0) {
                throw new DslCompilationException("Syntax errors in: " + filePath);
            }

            DiscoveringPass discovery = new DiscoveringPass(filePath);
            Node root = discovery.visit(tree);

            for (Diagnostic error : discovery.getErrors()) {
                root.addError(error.message());
            }

            return root;

        } catch (IOException e) {
            throw new DslCompilationException("Failed to read file: " + filePath);
        }
    }

    /**
     * 收集所有节点树中的错误诊断信息。
     */
    private List<Diagnostic> collectAllErrors(Collection<Node> roots) {
        List<Diagnostic> errors = new ArrayList<>();
        for (Node root : roots) {
            collectErrorsRecursive(root, errors);
        }
        return errors;
    }

    /**
     * 递归收集节点及其子树的错误。
     */
    private void collectErrorsRecursive(Node node, List<Diagnostic> errors) {
        if (node == null) return;

        errors.addAll(node.getAllErrors());

        for (Node child : node.children()) {
            collectErrorsRecursive(child, errors);
        }
    }
}
