package com.flowaid.core.dsl.resolver.indexing;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Node;

public interface IndexingPass {

    void index(Node node, String moduleName);

    static IndexingPass create(ModuleContext context) {
        return new DefaultIndexingPass(context);
    }
}