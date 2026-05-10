package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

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

    private final String identifier;

    protected FlowaidFile(String identifier, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.identifier = identifier;
    }

    /** 文件名称 */
    public String identifier() {
        return identifier;
    }
}