package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import org.junit.Test;

import java.io.File;
import java.util.List;

import static org.junit.Assert.*;

public class CrossModuleReferenceTest {

    @Test
    public void shouldResolveCrossModuleCallReference() {
        File modulePath = new File("src/test/.flowaid/modules/order/order.module");
        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        ServiceFile orderService = context.getService("OrderService").orElse(null);
        assertNotNull("OrderService should exist", orderService);

        System.out.println("=== Module Context ===");
        System.out.println("Modules: " + context.allModules().keySet());
        System.out.println("Services: " + context.allServices().keySet());
        System.out.println("Global scope symbols: " + context.getGlobalSymbols().allSymbols().keySet());

        var moduleScope = context.getGlobalSymbols().getChildScope("order");
        System.out.println("Module 'order' scope exists: " + moduleScope.isPresent());
        if (moduleScope.isPresent()) {
            System.out.println("Module 'order' scope symbols: " + moduleScope.get().allSymbols().keySet());
        }

        List<CallReference> allCalls = orderService.methods().stream()
                .flatMap(m -> m.callReferenceList().stream())
                .toList();

        System.out.println("=== All Call References in OrderService ===");
        for (CallReference call : allCalls) {
            if (call.module() != null) {
                System.out.println("3-segment: " + call.module().rawText() + "." + call.file().rawText() + "." + call.method());
            } else {
                System.out.println("2-segment: " + call.file().rawText() + "." + call.method());
            }
            System.out.println("  module: " + (call.module() != null ? call.module().rawText() + " resolved=" + call.module().isResolved() : "null"));
            System.out.println("  file: " + (call.file() != null ? call.file().rawText() + " resolved=" + call.file().isResolved() : "null"));
            System.out.println("  method: " + call.method());

            if (call.file() != null && call.file().isResolved()) {
                System.out.println("  -> Resolved to: " + call.file().target().identifier());
            }
        }

        assertFalse("Should have call references", allCalls.isEmpty());
    }
}