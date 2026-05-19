package com.flowaid.core.dsl.linking;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.context.SymbolTable;
import com.flowaid.core.dsl.model.core.Node;

public interface LinkingPass {

    void link(Node node, FileMeta fileMeta);

    void link(Node node, SymbolTable currentScope);

    static LinkingPass create(ModuleContext context) {
        return new DefaultLinkingPass(context);
    }
}