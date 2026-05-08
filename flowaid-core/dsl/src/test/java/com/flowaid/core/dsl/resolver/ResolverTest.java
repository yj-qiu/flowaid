package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.DslProcessor;
import com.flowaid.core.dsl.FlowaidDslProcessor;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import org.junit.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.Assert.*;

public class ResolverTest {

    @Test
    public void shouldResolveCrossModuleAndInlineTypes() {
        Path modulePath = Path.of("src/test/.flowaid");
        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        System.out.println("=== Module Context ===");
        System.out.println("Modules: " + context.allModules().keySet());
        System.out.println("Services: " + context.allServices().keySet());
        System.out.println("Entities: " + context.allEntities().keySet());
        System.out.println("Global scope symbols: " + context.getGlobalSymbols().allSymbols().keySet());

        var moduleScope = context.getGlobalSymbols().getChildScope("order");
        System.out.println("Module 'order' scope exists: " + moduleScope.isPresent());
        moduleScope.ifPresent(symbolTable -> System.out.println("Module 'order' scope symbols: " + symbolTable.allSymbols().keySet()));

        ServiceFile orderService = context.getService("OrderService", "order").orElse(null);
        assertNotNull("OrderService should exist", orderService);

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

        ControllerFile orderController = context.getController("OrderController", "order").orElse(null);
        assertNotNull("OrderController should exist", orderController);

        List<Delegates> allDeles = orderController.endpoints().stream()
                .flatMap(endpoint -> endpoint.delegates().stream())
                .toList();

        System.out.println("=== All Delegates in OrderController ===");
        for (Delegates dele : allDeles) {
            System.out.println("Delegates: " + dele.service().rawText() + "." + dele.method());

            System.out.println("  service: " + (dele.service() != null ? dele.service().rawText() + " resolved=" + dele.service().isResolved() : "null"));
            System.out.println("  method: " + dele.method());

            if (dele.service() != null && dele.service().isResolved()) {
                System.out.println("  -> Resolved to: " + dele.service().target().identifier());
            }
        }

        System.out.println("=== All Enums in OrderController ===");
        List<Parameter> parameters = orderController.endpoints().stream().flatMap(endpoint -> endpoint.parameterList().stream()).toList();
        parameters.forEach(p -> p.defaultValue().filter(v -> v.enumFile() != null).ifPresent(v -> System.out.println(v.enumFile().rawText() + " isResolved: " + v.enumFile().isResolved())));

        System.out.println("=== Promoted Inline Entities ===");
        context.allEntities().forEach((key, entity) -> {
            if (key.contains("$")) {
                System.out.println("Inline entity: " + key);
                if (entity.entityBody() != null) {
                    entity.entityBody().forEach(field ->
                            System.out.println("  - " + field.identifier() + ": " + (field.type() != null ? field.type().getTypeName() : "unknown"))
                    );
                }
            }
        });

        System.out.println("=== Promoted Inline Enums ===");
        context.allEnums().forEach((key, enumFile) -> {
            if (key.contains("$")) {
                System.out.println("Inline enum: " + key);
                System.out.println("  values: " + enumFile.enumBody());
            }
        });

    }
}