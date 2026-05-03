package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * DSL 处理器主入口，整合 3-Pass 流水线。
 *
 * <h2>处理流程</h2>
 * <pre>
 *     .flowaid/modules/{moduleName}/*
 *            │
 *            ▼
 *     ┌─────────────────────────┐
 *     │ 1. 文件结构扫描           │  根据父目录确定 moduleName，收集所有 DSL 文件
 *     └────────────┬────────────┘
 *                  │
 *                  ▼
 *     ┌─────────────────────────┐
 *     │ 2. DiscoveryPass        │  ANTLR4 解析 → AST → Node 树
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

        // 步骤2: DiscoveryPass - 解析每个文件为 Node 树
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

        List<Diagnostic> allErrors = collectAllErrors(pathToNode.values());
        if (!allErrors.isEmpty()) {
            throw new DslCompilationException("DSL compilation failed", allErrors);
        }

        // 步骤3: IndexingPass - 先处理 .module 文件建立模块作用域，再处理其他文件
        IndexingPass indexingPass = new IndexingPass(context);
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

        allErrors = collectAllErrors(pathToNode.values());
        if (!allErrors.isEmpty()) {
            throw new DslCompilationException("DSL compilation failed", allErrors);
        }

        // 步骤4: LinkingPass - 引用链接
        LinkingPass linkingPass = new LinkingPass(context);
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

//        debugPrintTree(pathToNode);

        allErrors = collectAllErrors(pathToNode.values());
        if (!allErrors.isEmpty()) {
            throw new DslCompilationException("DSL compilation failed", allErrors);
        }

        // 步骤5: 收集所有错误
        allErrors = collectAllErrors(pathToNode.values());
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

            DiscoveryPass discovery = new DiscoveryPass(filePath);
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

    private void debugPrintTree(Map<Path, Node> pathToNode) {
        System.out.println("\n=== Node Tree Debug ===");
        for (var entry : pathToNode.entrySet()) {
            System.out.println("\n--- File: " + entry.getKey().getFileName() + " ---");
            debugPrintNode(entry.getValue(), 0);
        }
        System.out.println("\n=== End Debug ===");
    }

    private void debugPrintNode(Node node, int indent) {
        if (node == null) return;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indent; i++) sb.append("  ");
        String prefix = sb.toString();

        String className = node.getClass().getSimpleName();
        List<Diagnostic> errors = node.getAllErrors();
        String errorInfo = errors.isEmpty() ? "" : " [ERRORS: " + errors.size() + "]";
        System.out.println(prefix + className + errorInfo);

        // 打印特殊字段
        if (node instanceof com.flowaid.core.dsl.model.definition.ServiceFile service) {
            System.out.println(prefix + "  identifier: " + service.identifier());
            System.out.println(prefix + "  methods: " + service.methods().size());
        } else if (node instanceof com.flowaid.core.dsl.model.definition.EntityFile entity) {
            System.out.println(prefix + "  identifier: " + entity.identifier());
            System.out.println(prefix + "  fields: " + entity.entityBody().size());
        } else if (node instanceof com.flowaid.core.dsl.model.component.CallReference callRef) {
            if (callRef.module() != null) {
                System.out.println(prefix + "  module: " + callRef.module().rawText() + " resolved=" + callRef.module().isResolved() + " errors=" + callRef.module().getAllErrors().size());
            }
            if (callRef.file() != null) {
                System.out.println(prefix + "  file: " + callRef.file().rawText() + " resolved=" + callRef.file().isResolved() + " errors=" + callRef.file().getAllErrors().size());
            }
            if (callRef.method() != null) {
                System.out.println(prefix + "  method: " + callRef.method().rawText() + " resolved=" + callRef.method().isResolved() + " errors=" + callRef.method().getAllErrors().size());
            }
        }

        for (Node child : node.children()) {
            debugPrintNode(child, indent + 1);
        }
    }
}
