package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.nio.file.Path;

/**
 * DSL 文件的抽象基类。
 *
 * 所有 DSL 文件类型（Module, Service, Entity, Enum, Controller, Util, Component）
 * 都继承自此类，提供统一的位置信息管理。
 *
 * @see ModuleFile
 * @see ServiceFile
 * @see EntityFile
 * @see EnumFile
 * @see ControllerFile
 * @see UtilFile
 * @see ComponentFile
 */
public abstract class FlowaidFile extends Node {

    protected FlowaidFile(Range range, Path filePath) {
        super(range, filePath);
    }
}
