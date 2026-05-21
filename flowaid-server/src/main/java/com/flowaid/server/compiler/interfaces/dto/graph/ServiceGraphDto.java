package com.flowaid.server.compiler.interfaces.dto.graph;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceGraphDto {
    private List<ServiceNodeDto> nodes = new ArrayList<>();
    private List<ServiceEdgeDto> edges = new ArrayList<>();

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ServiceNodeDto {
        private String id;
        private String module;
        private String name;
        private List<MethodDto> methods = new ArrayList<>();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MethodDto {
        private String name;
        private List<ParamDto> params = new ArrayList<>();
        private String returnType;
        private List<CallRefDto> calls = new ArrayList<>();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ParamDto {
        private String name;
        private String type;
        private boolean optional;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CallRefDto {
        private String module;
        private String service;
        private String method;
        private String fullId;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ServiceEdgeDto {
        private String source;
        private String target;
        private String type;
    }
}
