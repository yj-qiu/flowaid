package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 工具类文件，对应 DSL 中的 util 关键字。
 *
 * DSL 示例：
 * <pre>
 * util IdGenerator {
 *     description: "ID生成工具";
 *
 *     method generate(type: String): String {}
 *     method generateSnowflake(): Long;
 * }
 * </pre>
 */
public class UtilFile extends FlowaidFile {

    private final Reference<UtilFile> extends_;
    private final Description description;
    private final List<MethodDeclaration> methods;

    public UtilFile(String identifier, Reference<UtilFile> extends_, Description description,
                   List<MethodDeclaration> methods, Range range, FileMeta fileMeta) {
        super(identifier, range, fileMeta);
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

    public Optional<Reference<UtilFile>> extends_() {
        return Optional.ofNullable(extends_);
    }

    public Optional<Description> description() {
        return Optional.ofNullable(description);
    }

    public List<MethodDeclaration> methods() {
        return methods;
    }
}
