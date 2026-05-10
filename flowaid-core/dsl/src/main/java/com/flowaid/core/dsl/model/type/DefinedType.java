package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.FlowaidFile;

import java.util.List;

public class DefinedType extends Type {

    private final String identifier;
    private final Reference<FlowaidFile> reference;

    public DefinedType(String identifier, Range range, FileMeta fileMeta) {
        super(range, fileMeta);
        this.identifier = identifier;
        this.reference = Reference.single(identifier, fileMeta, range, FlowaidFile.class);
    }

    @Override
    public List<Node> children() {
        return List.of();
    }

    @Override
    public String getTypeName() {
        return identifier;
    }

    public String identifier() {
        return identifier;
    }

    public Reference<FlowaidFile> reference() {
        return reference;
    }
}
