package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Reference;

public class UnresolvedReferenceValidator implements Validator {

    @Override
    public String name() {
        return "UnresolvedReferenceValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.NodeVisited nodeEvent) {
            validateReferenceTree(nodeEvent.node(), context);
        }
    }

    private void validateReferenceTree(Node node, ValidatingContext context) {
        if (node == null) return;

        if (node instanceof Reference<?> ref) {
            if (!ref.isResolved()) {
                context.addError(
                        "Unresolved reference: " + ref.rawText(),
                        ref.range(),
                        ref.fileMeta()
                );
            }
        } else {
            for (Node child : node.children()) {
                validateReferenceTree(child, context);
            }
        }
    }
}