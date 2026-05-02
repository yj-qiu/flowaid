package com.flowaid.core.dsl.resolver;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.*;
import org.junit.Test;

import java.io.File;
import java.util.List;

import static org.junit.Assert.*;

public class FlowaidDslProcessorTest {

    @Test
    public void shouldProcessSingleEntityFile() {
        File entityFile = new File("src/test/.flowaid/modules/order/entities/Address.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(entityFile);

        assertNotNull(context);
        assertFalse(context.allEntities().isEmpty());
    }

    @Test
    public void shouldProcessOrderModuleWithAutoDiscovery() {
        File flowaidDir = new File("src/test/.flowaid");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(flowaidDir);

        assertNotNull(context);
        assertFalse(context.allModules().isEmpty());
        assertFalse(context.allEntities().isEmpty());
        assertFalse(context.allServices().isEmpty());
    }

    @Test
    public void shouldParseEntityWithExtends() {
        File baseEntityFile = new File("src/test/.flowaid/modules/order/entities/BaseEntity.fld");
        File userEntityFile = new File("src/test/.flowaid/modules/order/entities/User.fld");
        File roleEntityFile = new File("src/test/.flowaid/modules/order/entities/Role.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(List.of(baseEntityFile, userEntityFile, roleEntityFile));

        EntityFile userEntity = context.allEntities().get("User");
        assertNotNull("User entity should be found", userEntity);
        assertTrue("User should extend something", userEntity.extends_().isPresent());
    }

    @Test
    public void shouldParseServiceWithMethods() {
        File serviceFile = new File("src/test/.flowaid/modules/order/services/UserService.fld");
        File userEntityFile = new File("src/test/.flowaid/modules/order/entities/User.fld");
        File roleEntityFile = new File("src/test/.flowaid/modules/order/entities/Role.fld");
        File userStatusFile = new File("src/test/.flowaid/modules/order/entities/enum/UserStatus.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(List.of(serviceFile, userEntityFile, roleEntityFile, userStatusFile));

        ServiceFile service = context.allServices().get("UserService");
        assertNotNull("UserService should be found", service);
        assertFalse("UserService should have methods", service.methods().isEmpty());
    }

    @Test
    public void shouldParseEnumFile() {
        File enumFile = new File("src/test/.flowaid/modules/order/entities/enum/OrderStatus.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(enumFile);

        assertFalse("Should have enums", context.allEnums().isEmpty());
    }

    @Test
    public void shouldResolveEnumInModuleContext() {
        File flowaidDir = new File("src/test/.flowaid");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(flowaidDir);

        EnumFile orderStatus = context.getEnum("OrderStatus").orElse(null);
        assertNotNull("OrderStatus enum should be resolved via module", orderStatus);
    }

    @Test
    public void shouldParseUtilWithMethods() {
        File utilFile = new File("src/test/.flowaid/modules/order/utils/IdGenerator.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(utilFile);

        UtilFile util = context.allUtils().get("IdGenerator");
        assertNotNull("IdGenerator should be found", util);
        assertFalse("IdGenerator should have methods", util.methods().isEmpty());
    }

    @Test
    public void shouldParseComponentWithExtends() {
        File baseComponentFile = new File("src/test/.flowaid/modules/order/components/BaseComponent.fld");
        File loggingComponentFile = new File("src/test/.flowaid/modules/order/components/LoggingComponent.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(List.of(baseComponentFile, loggingComponentFile));

        ComponentFile loggingComponent = context.allComponents().get("LoggingComponent");
        assertNotNull("LoggingComponent should be found", loggingComponent);
        assertTrue("LoggingComponent should extend BaseComponent", loggingComponent.extends_().isPresent());
    }

    @Test
    public void shouldParseModuleWithReferences() {
        File flowaidDir = new File("src/test/.flowaid");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(flowaidDir);

        ModuleFile module = context.allModules().get("order");
        assertNotNull("order module should be found", module);
        assertFalse("order module should reference services", module.services().isEmpty());
        assertFalse("order module should reference entities", module.entities().isEmpty());
    }

    @Test(expected = DslCompilationException.class)
    public void shouldHandleNonExistentFile() {
        File nonExistentFile = new File("src/test/.flowaid/modules/non-existent.fld");

        DslProcessor processor = new FlowaidDslProcessor();
        processor.process(nonExistentFile);
    }
}
