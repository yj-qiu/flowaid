package com.flowaid.core.engine.template;

import java.util.List;

public record PathData(
    String path,
    List<PathSegmentData> segments
) {
    public record PathSegmentData(
        String value,
        boolean variable
    ) {
    }
}