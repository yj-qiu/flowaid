package com.flowaid.server.filesystem.domain.model.vo;

import com.baomidou.mybatisplus.annotation.EnumValue;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ResourceType {
    FILE(0, "文件"),
    DIRECTORY(1, "目录");

    @EnumValue
    private final int code;
    private final String desc;
}
