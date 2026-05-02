package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ModuleFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * 方法调用引用。
 *
 * 表示对其他服务方法的调用，用于业务建模和依赖分析。
 *
 * 支持两种形式：
 * <ul>
 *   <li>两段式：file.method（如 UserService.getUser）</li>
 *   <li>三段式：module.file.method（如 order.UserService.getUser）</li>
 * </ul>
 */
public class CallReference extends Node {

    private Reference<ModuleFile> module;
    private final Reference<ServiceFile> file;
    private final String method;

    public CallReference(Reference<ModuleFile> module, Reference<ServiceFile> file, String method,
                         Range range, Path filePath) {
        super(range, filePath);
        this.module = module;
        this.file = file;
        this.method = method;
    }

    @Override
    public List<Node> children() {
        return new ArrayList<>();
    }

    /** 模块引用（三段式时） */
    public Reference<ModuleFile> module() {
        return module;
    }

    /** 服务文件引用 */
    public Reference<ServiceFile> file() {
        return file;
    }

    /** 方法名称 */
    public String method() {
        return method;
    }

    public void setModule(Reference<ModuleFile> module) {
        this.module = module;
    }

    /** 获取完整路径段列表 */
    public List<String> getPathSegments() {
        if (module != null && module.isResolved()) {
            return List.of(module.target().identifier(), file.rawText(), method);
        }
        return List.of(file.rawText(), method);
    }
}
