package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * DSL 处理器主入口，整合 3-Pass 流水线。
 *
 * <h2>处理流程</h2>
 * <pre>
 *     源代码 (.fld / .module)
 *            │
 *            ▼
 *     ┌─────────────────┐
 *     │ 1. 文件收集      │  递归发现所有被引用的 .fld / .module 文件
 *     └────────┬────────┘
 *              ▼
 *     ┌─────────────────┐
 *     │ 2. 解析为 Node   │  ANTLR4 解析 → AST → Node 树
 *     └────────┬────────┘
 *              ▼
 *     ┌─────────────────┐
 *     │ 3. IndexingPass │  将定义注册到 ModuleContext 符号表
 *     └────────┬────────┘
 *              ▼
 *     ┌─────────────────┐
 *     │ 4. LinkingPass  │  解析 Reference，建立节点间连接
 *     └────────┬────────┘
 *              ▼
 *         ModuleContext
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

    /**
     * 从 .flowaid 工作目录解析所有模块。
     */
    @Override
    public ModuleContext process(Path flowaidDir) throws DslCompilationException {
        Path modulesDir = flowaidDir.resolve("modules");

        if (!Files.exists(modulesDir)) {
            throw new DslCompilationException("Modules directory not found: " + modulesDir);
        }

        List<Path> moduleFiles = collectModuleFiles(modulesDir);

        if (moduleFiles.isEmpty()) {
            throw new DslCompilationException("No module files found in: " + modulesDir);
        }

        return processModules(moduleFiles);
    }

    /**
     * 从多个模块文件解析（测试用）。
     */
    @Override
    public ModuleContext process(List<File> moduleFiles) throws DslCompilationException {
        List<Path> paths = moduleFiles.stream().map(File::toPath).toList();
        return processModules(paths);
    }

    /**
     * 从单个模块文件解析（测试用）。
     */
    @Override
    public ModuleContext process(File moduleFile) throws DslCompilationException {
        return processModules(List.of(moduleFile.toPath()));
    }

    /**
     * 处理多个模块文件。
     */
    private ModuleContext processModules(List<Path> moduleFiles) throws DslCompilationException {
        // 步骤1: 创建空的模块上下文
        ModuleContext context = new ModuleContext();

        // 步骤2: 递归收集所有 DSL 文件 (.module 进入 DiscoveryPass)
        Set<Path> allFiles = new HashSet<>();
        for (Path moduleFile : moduleFiles) {
            collectAllFiles(moduleFile, allFiles);
        }

        // 步骤3: 解析每个文件，构建 Node 树 (其他文件 进入 DiscoveryPass)
        Map<Path, Node> pathToNode = new HashMap<>();
        for (Path filePath : allFiles) {
            Node root = parseFile(filePath);
            if (root != null) {
                pathToNode.put(filePath, root);
            }
        }

        // 步骤4: IndexingPass - 索引构建
        IndexingPass indexingPass = new IndexingPass(context);
        for (Node root : pathToNode.values()) {
            indexingPass.index(root);
        }

        // 步骤5: LinkingPass - 引用链接
        LinkingPass linkingPass = new LinkingPass(context);
        for (Node root : pathToNode.values()) {
            linkingPass.link(root);
        }

        // 步骤6: 收集所有错误
        List<Diagnostic> allErrors = collectAllErrors(pathToNode.values());
        if (!allErrors.isEmpty()) {
            throw new DslCompilationException("DSL compilation failed", allErrors);
        }

        return context;
    }

    /**
     * 扫描 modules 目录，收集所有子文件夹中的 .module 文件。
     */
    private List<Path> collectModuleFiles(Path modulesDir) {
        List<Path> moduleFiles = new ArrayList<>();

        try {
            Files.walk(modulesDir, 1)
                    .filter(Files::isDirectory)
                    .filter(dir -> !dir.equals(modulesDir))
                    .forEach(moduleDir -> {
                        try {
                            Files.walk(moduleDir)
                                    .filter(Files::isRegularFile)
                                    .filter(p -> p.toString().endsWith(".module"))
                                    .forEach(moduleFiles::add);
                        } catch (IOException e) {
                            // 忽略无法访问的目录
                        }
                    });
        } catch (IOException e) {
            throw new DslCompilationException("Failed to scan modules directory: " + modulesDir);
        }

        return moduleFiles;
    }

    /**
     * 递归收集所有 DSL 文件。
     */
    private void collectAllFiles(Path sourcePath, Set<Path> discovered) {
        if (discovered.contains(sourcePath)) {
            return;
        }

        try {
            if (!Files.exists(sourcePath)) {
                throw new DslCompilationException("File not found: " + sourcePath);
            }

            String pathStr = sourcePath.toString();
            if (!pathStr.endsWith(".fld") && !pathStr.endsWith(".module")) { // 只收集DSL文件
                return;
            }

            discovered.add(sourcePath);

            // 1. 获取输入流
            CharStream charStream = CharStreams.fromFileName(sourcePath.toString());

            // 2. ANTLR4解析
            FlowaidDSLLexer lexer = new FlowaidDSLLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            FlowaidDSLParser parser = new FlowaidDSLParser(tokens);
            ParseTree tree = parser.flowaidFile();

            // 3. DiscoveryPass
            DiscoveryPass discovery = new DiscoveryPass(sourcePath);
            Node root = discovery.visit(tree);

            if (root instanceof ModuleFile module) {
                collectFromModule(module, sourcePath, discovered);
            }

        } catch (IOException e) {
            throw new DslCompilationException("Failed to read file: " + sourcePath);
        }
    }

    /**
     * 从模块文件收集其引用的所有文件。
     */
    private void collectFromModule(ModuleFile module, Path modulePath, Set<Path> discovered) {
        Path baseDir = modulePath.getParent();

        Set<String> referencedNames = new HashSet<>();
        referencedNames.addAll(module.services().stream()
                .map(Reference::rawText)
                .collect(java.util.stream.Collectors.toSet())
        );
        referencedNames.addAll(module.controllers().stream()
                .map(Reference::rawText)
                .collect(java.util.stream.Collectors.toSet())
        );
        referencedNames.addAll(module.entities().stream()
                .map(Reference::rawText)
                .collect(java.util.stream.Collectors.toSet())
        );
        referencedNames.addAll(module.utils().stream()
                .map(Reference::rawText)
                .collect(java.util.stream.Collectors.toSet())
        );
        referencedNames.addAll(module.components().stream()
                .map(Reference::rawText)
                .collect(java.util.stream.Collectors.toSet())
        );

        for (String name : referencedNames) {
            Path filePath = findFileInDirectory(baseDir, name);
            if (filePath != null) {
                collectAllFiles(filePath, discovered);
            }
        }
    }

    /**
     * 解析单个 DSL 文件为 Node 树。
     */
    private Node parseFile(Path sourcePath) {
        try {
            CharStream charStream = CharStreams.fromFileName(sourcePath.toString());

            FlowaidDSLLexer lexer = new FlowaidDSLLexer(charStream);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            FlowaidDSLParser parser = new FlowaidDSLParser(tokens);
            ParseTree tree = parser.flowaidFile();

            if (parser.getNumberOfSyntaxErrors() > 0) {
                throw new DslCompilationException("Syntax errors in: " + sourcePath);
            }

            DiscoveryPass discovery = new DiscoveryPass(sourcePath);
            Node root = discovery.visit(tree);

            for (Diagnostic error : discovery.getErrors()) {
                root.addError(error.message());
            }

            return root;

        } catch (IOException e) {
            throw new DslCompilationException("Failed to read file: " + sourcePath);
        }
    }

    /**
     * 在目录中查找指定名称的 .fld 文件。
     */
    private Path findFileInDirectory(Path baseDir, String fileName) {
        try {
            return Files.walk(baseDir)
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".fld"))
                    .filter(p -> p.getFileName().toString().equals(fileName + ".fld"))
                    .findFirst()
                    .orElse(null);
        } catch (IOException e) {
            return null;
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
