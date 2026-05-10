package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.linking.LinkingPass;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;

import java.util.ArrayList;
import java.util.List;

/**
 * 方法调用引用。
 * </br>
 * 表示对其他服务方法的调用，用于业务建模和依赖分析。
 * </br>
 * 支持两种形式：
 * <ul>
 *   <li>两段式：file.method（如 UserService.getUser）</li>
 *   <li>三段式：module.file.method（如 order.UserService.getUser）</li>
 * </ul>
 */
public class CallReference extends Node {

    private Reference<ModuleFile> module;
    private final Reference<FlowaidFile> file;
    private final Reference<MethodDeclaration> method;

    public CallReference(Reference<ModuleFile> module, Reference<FlowaidFile> file, Reference<MethodDeclaration> method,
                         Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.module = module;
        this.file = file;
        this.method = method;
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (module != null) children.add(module);
        if (file != null) children.add(file);
        if (method != null) children.add(method);
        return children;
    }

    /**
     * 模块引用（三段式时）
     */
    public Reference<ModuleFile> module() {
        return module;
    }

    /**
     * 服务文件引用
     */
    public Reference<FlowaidFile> file() {
        return file;
    }

    /**
     * 方法名称
     */
    public Reference<MethodDeclaration> method() {
        return method;
    }

    /**
     * 在{@link LinkingPass}，两段式引用会升级为三段式引用，此时会设置模块引用
     * 仅供 LinkingPass 在模块内调用，禁止在其他位置使用
     *
     * @param module 模块引用
     */
    public void setModule(Reference<ModuleFile> module) {
        this.module = module;
    }

    @Override
    public String toString() {
        return "CallReference{" +
                "module=" + module +
                ", file=" + file +
                ", method=" + method +
                '}';
    }
}