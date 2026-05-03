package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 组件文件，对应 DSL 中的 component 关键字。
 *
 * DSL 示例：
 * <pre>
 * component LoggingComponent {
 *     description: "日志记录组件";
 *
 *     method log(message: String): void;
 *     method logWithLevel(level: String, message: String): void;
 * }
 * </pre>
 */
public class ComponentFile extends FlowaidFile {

    private final String identifier;
    private final Reference<ComponentFile> extends_;
    private final Description description;
    private final List<MethodDeclaration> methods;

    public ComponentFile(String identifier, Reference<ComponentFile> extends_, Description description,
                       List<MethodDeclaration> methods, Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.extends_ = extends_;
        this.description = description;
        this.methods = List.copyOf(methods);
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (extends_ != null) children.add(extends_);
        if (description != null) children.add(description);
        children.addAll(methods);
        return children;
    }

    /** 组件名称 */
    public String identifier() {
        return identifier;
    }

    /** 父组件引用（extends） */
    public Optional<Reference<ComponentFile>> extends_() {
        return Optional.ofNullable(extends_);
    }

    /** 组件描述 */
    public Optional<Description> description() {
        return Optional.ofNullable(description);
    }

    /** 方法列表 */
    public List<MethodDeclaration> methods() {
        return methods;
    }
}
