package com.flowaid.core.engine.util;

import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ComponentFile;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.definition.UtilFile;
import com.flowaid.core.engine.FileType;

public class TypeUtils {

    public static FileType resolveFileType(String typeName) {
        if (typeName == null) {
            return null;
        }
        if (typeName.endsWith("Request")) {
            return FileType.REQUEST;
        }
        if (typeName.endsWith("Response")) {
            return FileType.RESPONSE;
        }
        return null;
    }

    public static FileType resolveFileType(Reference<FlowaidFile> fileRef) {
        Class<?> expectedType = fileRef.expectedType();

        if (expectedType == FlowaidFile.class || expectedType == null) {
            String identifier = fileRef.getSingleSegment();
            if (identifier != null) {
                if (identifier.endsWith("Request")) return FileType.REQUEST;
                if (identifier.endsWith("Response")) return FileType.RESPONSE;
                if (identifier.endsWith("Service")) return FileType.SERVICE;
                if (identifier.endsWith("Component")) return FileType.COMPONENT;
                if (identifier.endsWith("Controller")) return FileType.CONTROLLER;
                if (identifier.endsWith("Utils")) return FileType.UTIL;
                if (identifier.endsWith("Mapper")) return FileType.MAPPER;
            }
            return FileType.ENTITY;
        }

        if (expectedType == EntityFile.class) {
            String identifier = fileRef.getSingleSegment();
            if (identifier != null) {
                if (identifier.endsWith("Request")) {
                    return FileType.REQUEST;
                }
                if (identifier.endsWith("Response")) {
                    return FileType.RESPONSE;
                }
            }
            return FileType.ENTITY;
        }

        if (expectedType == ServiceFile.class) {
            return FileType.SERVICE;
        }
        if (expectedType == ControllerFile.class) {
            return FileType.CONTROLLER;
        }
        if (expectedType == EnumFile.class) {
            return FileType.ENUM;
        }
        if (expectedType == UtilFile.class) {
            return FileType.UTIL;
        }
        if (expectedType == ComponentFile.class) {
            return FileType.COMPONENT;
        }

        return null;
    }
}
