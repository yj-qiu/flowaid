package com.flowaid.core.dsl.model.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.ArrayList;
import java.util.List;

/**
 * HTTP 路径。
 * </br>
 * DSL 示例：
 * <pre>
 * /users/:id/orders/:orderId
 * </pre>
 *
 * @see PathSegment
 */
public class Path extends Node {

    private final List<PathSegment> segments;

    public Path(List<PathSegment> segments, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.segments = List.copyOf(segments);
    }

    @Override
    public List<Node> children() {
        return new ArrayList<>(segments);
    }

    /** 路径段列表 */
    public List<PathSegment> segments() {
        return segments;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (PathSegment segment : segments) {
            if (segment.isVariable()) {
                sb.append("/{").append(segment.value()).append("}");
            } else {
                sb.append("/").append(segment.value());
            }
        }
        return sb.toString();
    }
}