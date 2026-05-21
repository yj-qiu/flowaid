package com.flowaid.server.compiler.interfaces.dto.graph;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntityGraphDto {
    private List<EntityNodeDto> nodes = new ArrayList<>();
    private List<EntityEdgeDto> edges = new ArrayList<>();

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EntityNodeDto {
        private String id;
        private String module;
        private String name;
        private List<FieldDto> fields = new ArrayList<>();
        private String extends_;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FieldDto {
        private String name;
        private String type;
        private boolean optional;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EntityEdgeDto {
        private String source;
        private String target;
        private String type;
        private String label;
    }
}
