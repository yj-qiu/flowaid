package com.flowaid.core.dsl.model.context;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.definition.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class ModuleContextTest {

    private ModuleContext context;
    private FileMeta fileMeta;

    @Before
    public void setUp() {
        context = new ModuleContext();
        fileMeta = new FileMeta("order", "order.module", "order/order/order.module");
    }

    @Test
    public void testAddModule() {
        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                Range.of(1, 1), fileMeta
        );

        context.addModule(module);

        assertEquals(1, context.allModules().size());
        assertTrue(context.getModule("order").isPresent());
    }

    @Test
    public void testGetGlobalSymbols() {
        assertNotNull(context.getGlobalSymbols());
        assertTrue(context.getGlobalSymbols().isRoot());
    }

    @Test
    public void testAddAndGetService() {
        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), fileMeta);
        context.ensureModuleScope("order");
        context.addService(service, "order");

        Optional<ServiceFile> found = context.getService("OrderService", "order");
        assertTrue(found.isPresent());
        assertEquals("OrderService", found.get().identifier());
    }

    @Test
    public void testAddAndGetController() {
        ControllerFile controller = new ControllerFile("OrderController", null, null, List.of(), Range.of(1, 1), fileMeta);
        context.ensureModuleScope("order");
        context.addController(controller, "order");

        Optional<ControllerFile> found = context.getController("OrderController", "order");
        assertTrue(found.isPresent());
        assertEquals("OrderController", found.get().identifier());
    }

    @Test
    public void testAddAndGetEntity() {
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), fileMeta);
        context.ensureModuleScope("order");
        context.addEntity(entity, "order");

        Optional<EntityFile> found = context.getEntity("User", "order");
        assertTrue(found.isPresent());
        assertEquals("User", found.get().identifier());
    }

    @Test
    public void testAddAndGetEnum() {
        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE"), Range.of(1, 1), fileMeta);
        context.ensureModuleScope("order");
        context.addEnum(enumFile, "order");

        Optional<EnumFile> found = context.getEnum("Status", "order");
        assertTrue(found.isPresent());
        assertEquals("Status", found.get().identifier());
    }

    @Test
    public void testAddAndGetUtil() {
        UtilFile util = new UtilFile("StringUtil", null, null, List.of(), Range.of(1, 1), fileMeta);
        context.ensureModuleScope("order");
        context.addUtil(util, "order");

        Optional<UtilFile> found = context.getUtil("StringUtil", "order");
        assertTrue(found.isPresent());
        assertEquals("StringUtil", found.get().identifier());
    }

    @Test
    public void testAddAndGetComponent() {
        ComponentFile component = new ComponentFile("Calculator", null, null, List.of(), Range.of(1, 1), fileMeta);
        context.ensureModuleScope("order");
        context.addComponent(component, "order");

        Optional<ComponentFile> found = context.getComponent("Calculator", "order");
        assertTrue(found.isPresent());
        assertEquals("Calculator", found.get().identifier());
    }

    @Test
    public void testGetService_NotFound() {
        context.ensureModuleScope("order");

        Optional<ServiceFile> found = context.getService("NonExistent", "order");
        assertFalse(found.isPresent());
    }

    @Test
    public void testGetModule_NotFound() {
        Optional<ModuleFile> found = context.getModule("NonExistent");
        assertFalse(found.isPresent());
    }

    @Test
    public void testResolveGlobal() {
        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                Range.of(1, 1), fileMeta
        );
        context.addModule(module);

        Optional<Node> resolved = context.resolveGlobal("order");
        assertTrue(resolved.isPresent());
    }

    @Test
    public void testResolvePath() {
        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                Range.of(1, 1), fileMeta
        );
        context.addModule(module);

        Optional<Node> resolved = context.resolvePath(List.of("order"));
        assertTrue(resolved.isPresent());
    }

    @Test
    public void testResolvePath_NotFound() {
        Optional<Node> resolved = context.resolvePath(List.of("nonExistent"));
        assertFalse(resolved.isPresent());
    }

    @Test
    public void testEnsureModuleScope() {
        context.ensureModuleScope("order");

        assertNotNull(context.getModuleScope("order"));
    }

    @Test
    public void testAllModules() {
        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                Range.of(1, 1), fileMeta
        );
        context.addModule(module);

        Map<String, ModuleFile> modules = context.allModules();
        assertEquals(1, modules.size());
        assertTrue(modules.containsKey("order"));
    }

    @Test
    public void testAddDiagnostic() {
        Diagnostic diag = Diagnostic.error("Test error", Range.of(1, 1), fileMeta);
        context.addDiagnostic(diag);

        assertEquals(1, context.getDiagnostics().size());
    }

    @Test
    public void testAddDiagnostics() {
        Diagnostic diag1 = Diagnostic.error("Error 1", Range.of(1, 1), fileMeta);
        Diagnostic diag2 = Diagnostic.warning("Warning 1", Range.of(2, 1), fileMeta);
        context.addDiagnostics(List.of(diag1, diag2));

        assertEquals(2, context.getDiagnostics().size());
    }

    @Test
    public void testSetAllFiles() {
        FileMeta file1 = new FileMeta("order", "User.fld", "order/User.fld");
        FileMeta file2 = new FileMeta("order", "Order.fld", "order/Order.fld");

        context.setAllFiles(List.of(file1, file2));

        assertEquals(2, context.getAllFiles().size());
    }

    @Test
    public void testSetAllFiles_Null() {
        context.setAllFiles(null);

        assertTrue(context.getAllFiles().isEmpty());
    }
}