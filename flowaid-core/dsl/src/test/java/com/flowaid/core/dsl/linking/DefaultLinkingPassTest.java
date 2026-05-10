package com.flowaid.core.dsl.linking;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.context.SymbolTable;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.type.EntityType;
import com.flowaid.core.dsl.model.type.EnumType;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

@SuppressWarnings("rawtypes")
public class DefaultLinkingPassTest {

    private ModuleContext context;
    private DefaultLinkingPass linkingPass;
    private FileMeta orderMeta;
    private FileMeta userMeta;
    private FileMeta statusMeta;

    @Before
    public void setUp() {
        context = new ModuleContext();
        linkingPass = new DefaultLinkingPass(context);
        orderMeta = new FileMeta("order", "order.module", "order/order/order.module");
        userMeta = new FileMeta("order", "User.fld", "order/User.fld");
        statusMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
    }

    private void setupModuleScope() {
        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        moduleScope.createChildScope("User");
        moduleScope.createChildScope("Status");
        moduleScope.createChildScope("OrderService");
    }

    @Test
    public void testLink_NullNode() {
        linkingPass.link((Node) null);
    }

    @Test
    public void testLinkWithNullScope() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        EntityType entityType = new EntityType("User", Range.of(1, 1), fileMeta);

        linkingPass.link(entityType, null);
    }

    @Test
    public void testLink_EntityTypeInline() {
        EntityType inlineType = new EntityType(List.of(), Range.of(1, 1), userMeta);

        setupModuleScope();

        linkingPass.link(inlineType, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_EnumTypeInline() {
        EnumType inlineType = new EnumType(List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), statusMeta);

        setupModuleScope();

        linkingPass.link(inlineType, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_EntityTypeReference() {
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), userMeta);
        context.addEntity(entity, "order");

        EntityType entityType = new EntityType("User", Range.of(1, 1), userMeta);

        setupModuleScope();

        linkingPass.link(entityType, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_EnumTypeReference() {
        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE"), Range.of(1, 1), statusMeta);
        context.addEnum(enumFile, "order");

        EnumType enumType = new EnumType("Status", Range.of(1, 1), statusMeta);

        setupModuleScope();

        linkingPass.link(enumType, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_Literal_NoEnumFile() {
        Literal literal = new Literal(null, "42", Range.of(1, 1), userMeta);

        linkingPass.link(literal, context.getGlobalSymbols());
    }

    @Test
    public void testLink_Literal_WithEnumFile() {
        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE"), Range.of(1, 1), statusMeta);
        context.addEnum(enumFile, "order");

        Reference enumRef = Reference.single("Status", statusMeta, Range.of(1, 1), EnumFile.class);
        enumRef.resolve(enumFile);

        Literal literal = new Literal(enumRef, "ACTIVE", Range.of(1, 1), userMeta);

        setupModuleScope();

        linkingPass.link(literal, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_Delegates_WithService() {
        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), orderMeta);
        context.addService(service, "order");

        Reference serviceRef = Reference.single("OrderService", orderMeta, Range.of(1, 1), ServiceFile.class);
        Reference methodRef = Reference.single("getById", orderMeta, Range.of(1, 1), MethodDeclaration.class);

        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 1), orderMeta);

        setupModuleScope();

        linkingPass.link(delegates, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_Delegates_NoService() {
        Reference methodRef = Reference.single("getById", orderMeta, Range.of(1, 1), MethodDeclaration.class);

        Delegates delegates = new Delegates(null, methodRef, Range.of(1, 1), orderMeta);

        setupModuleScope();

        linkingPass.link(delegates, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_CallReference_2Segment() {
        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), orderMeta);
        context.addService(service, "order");

        Reference fileRef = Reference.single("OrderService", orderMeta, Range.of(1, 1), ServiceFile.class);
        Reference methodRef = Reference.single("getById", orderMeta, Range.of(1, 1), MethodDeclaration.class);

        CallReference call = new CallReference(null, fileRef, methodRef, Range.of(1, 1), orderMeta);

        setupModuleScope();

        linkingPass.link(call, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_DefinedType_EntityResolved() {
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), userMeta);
        context.addEntity(entity, "order");

        FileMeta refMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        com.flowaid.core.dsl.model.type.DefinedType definedType =
                new com.flowaid.core.dsl.model.type.DefinedType("User", Range.of(1, 1), refMeta);

        setupModuleScope();

        linkingPass.link(definedType, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_DefinedType_NotResolved() {
        FileMeta refMeta = new FileMeta("order", "Order.fld", "order/Order.fld");
        com.flowaid.core.dsl.model.type.DefinedType definedType =
                new com.flowaid.core.dsl.model.type.DefinedType("NonExistent", Range.of(1, 1), refMeta);

        setupModuleScope();

        linkingPass.link(definedType, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_ServiceFile() {
        FileMeta serviceMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");
        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), serviceMeta);

        context.ensureModuleScope("order");
        context.addService(service, "order");

        linkingPass.link(service, context.getGlobalSymbols());
    }

    @Test
    public void testLink_EntityFile() {
        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), userMeta);

        context.ensureModuleScope("order");
        context.addEntity(entity, "order");

        linkingPass.link(entity, context.getGlobalSymbols());
    }

    @Test
    public void testLink_ControllerFile() {
        FileMeta ctrlMeta = new FileMeta("order", "OrderController.fld", "order/OrderController.fld");
        ControllerFile controller = new ControllerFile("OrderController", null, null, List.of(), Range.of(1, 1), ctrlMeta);

        context.ensureModuleScope("order");
        context.addController(controller, "order");

        linkingPass.link(controller, context.getGlobalSymbols());
    }

    @Test
    public void testLink_UtilFile() {
        FileMeta utilMeta = new FileMeta("order", "StringUtil.fld", "order/StringUtil.fld");
        UtilFile util = new UtilFile("StringUtil", null, null, List.of(), Range.of(1, 1), utilMeta);

        context.ensureModuleScope("order");
        context.addUtil(util, "order");

        linkingPass.link(util, context.getGlobalSymbols());
    }

    @Test
    public void testLink_ComponentFile() {
        FileMeta compMeta = new FileMeta("order", "Calculator.fld", "order/Calculator.fld");
        ComponentFile component = new ComponentFile("Calculator", null, null, List.of(), Range.of(1, 1), compMeta);

        context.ensureModuleScope("order");
        context.addComponent(component, "order");

        linkingPass.link(component, context.getGlobalSymbols());
    }

    @Test
    public void testLink_ModuleWithAllReferences() {
        FileMeta moduleMeta = new FileMeta("order", "order.module", "order/order/order.module");

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), orderMeta);
        Reference serviceRef = Reference.single("OrderService", orderMeta, Range.of(1, 1), ServiceFile.class);
        serviceRef.resolve(service);

        ControllerFile controller = new ControllerFile("OrderController", null, null, List.of(), Range.of(1, 1), orderMeta);
        Reference controllerRef = Reference.single("OrderController", orderMeta, Range.of(1, 1), ControllerFile.class);
        controllerRef.resolve(controller);

        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), userMeta);
        Reference entityRef = Reference.single("User", userMeta, Range.of(1, 1), EntityFile.class);
        entityRef.resolve(entity);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(serviceRef),
                List.of(controllerRef),
                List.of(entityRef),
                List.of(),
                List.of(),
                Range.of(1, 1), moduleMeta
        );

        context.ensureModuleScope("order");
        context.addService(service, "order");
        context.addController(controller, "order");
        context.addEntity(entity, "order");

        linkingPass.link(module, context.getGlobalSymbols());
    }

    @Test
    public void testLink_ModuleWithUnresolvedReference() {
        FileMeta moduleMeta = new FileMeta("order", "order.module", "order/order/order.module");

        Reference unresolvedRef = Reference.single("NonExistent", orderMeta, Range.of(1, 1), ServiceFile.class);

        ModuleFile module = new ModuleFile(
                "order", null,
                List.of(unresolvedRef),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                Range.of(1, 1), moduleMeta
        );

        context.ensureModuleScope("order");

        linkingPass.link(module, context.getGlobalSymbols());
    }

    @Test
    public void testLink_CallReference_2Segment_UnresolvedFile() {
        FileMeta serviceMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");

        Reference fileRef = Reference.single("NonExistentService", serviceMeta, Range.of(1, 1), ServiceFile.class);
        Reference methodRef = Reference.single("getById", serviceMeta, Range.of(1, 1), MethodDeclaration.class);

        CallReference call = new CallReference(null, fileRef, methodRef, Range.of(1, 1), serviceMeta);

        context.ensureModuleScope("order");

        linkingPass.link(call, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_Delegates_UnresolvedService() {
        Reference serviceRef = Reference.single("NonExistentService", orderMeta, Range.of(1, 1), ServiceFile.class);
        Reference methodRef = Reference.single("getById", orderMeta, Range.of(1, 1), MethodDeclaration.class);

        Delegates delegates = new Delegates(serviceRef, methodRef, Range.of(1, 1), orderMeta);

        context.ensureModuleScope("order");

        linkingPass.link(delegates, context.getGlobalSymbols().getChildScope("order").orElseThrow());
    }

    @Test
    public void testLink_CallReference_3Segment() {
        FileMeta productMeta = new FileMeta("product", "ProductService.fld", "product/ProductService.fld");

        ModuleFile productModule = new ModuleFile("product", null, List.of(), List.of(), List.of(), List.of(), List.of(), Range.of(1, 1), productMeta);
        context.addModule(productModule);
        context.ensureModuleScope("product");

        FileMeta serviceMeta = new FileMeta("product", "ProductService.fld", "product/ProductService.fld");
        ServiceFile productService = new ServiceFile("ProductService", null, null, List.of(), Range.of(1, 1), serviceMeta);
        context.addService(productService, "product");

        Reference moduleRef = Reference.single("product", productMeta, Range.of(1, 1), ModuleFile.class);
        Reference fileRef = Reference.single("ProductService", serviceMeta, Range.of(1, 1), ServiceFile.class);
        Reference methodRef = Reference.single("getById", serviceMeta, Range.of(1, 1), MethodDeclaration.class);

        CallReference call = new CallReference(moduleRef, fileRef, methodRef, Range.of(1, 1), orderMeta);

        linkingPass.link(call, context.getGlobalSymbols().getChildScope("product").orElseThrow());
    }

    @Test
    public void testLink_EntityTypeInlinePromotion() {
        FileMeta entityMeta = new FileMeta("order", "Order.fld", "order/Order.fld");

        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), entityMeta);
        FieldDeclaration field = new FieldDeclaration("name", stringType, null, Range.of(1, 5), entityMeta);
        EntityType inlineType = new EntityType(List.of(field), Range.of(1, 1), entityMeta);

        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        moduleScope.createChildScope("Order");

        linkingPass.link(inlineType, moduleScope);

        assertTrue(inlineType.reference().isPresent());
        assertTrue(inlineType.reference().get().isResolved());
    }

    @Test
    public void testLink_EntityTypeInlinePromotion_ReuseExisting() {
        FileMeta entityMeta = new FileMeta("order", "Order.fld", "order/Order.fld");

        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), entityMeta);
        FieldDeclaration field1 = new FieldDeclaration("name", stringType, null, Range.of(1, 5), entityMeta);

        EntityType type1 = new EntityType(List.of(field1), Range.of(1, 1), entityMeta);
        EntityType type2 = new EntityType(List.of(field1), Range.of(2, 1), entityMeta);

        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        moduleScope.createChildScope("Order");

        linkingPass.link(type1, moduleScope);
        linkingPass.link(type2, moduleScope);

        assertTrue(type1.reference().isPresent());
        assertTrue(type2.reference().isPresent());
        assertEquals(type1.reference().get().target(), type2.reference().get().target());
    }

    @Test
    public void testLink_EnumTypeInlinePromotion() {
        FileMeta entityMeta = new FileMeta("order", "Status.fld", "order/Status.fld");

        EnumType inlineType = new EnumType(List.of("ACTIVE", "INACTIVE"), Range.of(1, 1), entityMeta);

        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        moduleScope.createChildScope("Status");

        linkingPass.link(inlineType, moduleScope);

        assertTrue(inlineType.reference().isPresent());
        assertTrue(inlineType.reference().get().isResolved());
    }

    @Test
    public void testLink_DefinedType_ReferenceToEntityFile() {
        FileMeta entityMeta = new FileMeta("order", "User.fld", "order/User.fld");
        FileMeta refMeta = new FileMeta("order", "Order.fld", "order/Order.fld");

        EntityFile entity = new EntityFile("User", null, List.of(), Range.of(1, 1), entityMeta);
        context.addEntity(entity, "order");

        com.flowaid.core.dsl.model.type.DefinedType definedType =
                new com.flowaid.core.dsl.model.type.DefinedType("User", Range.of(1, 1), refMeta);

        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        SymbolTable childScope = moduleScope.createChildScope("SomeScope");
        moduleScope.define("User", entity);

        linkingPass.link(definedType, childScope);

        assertTrue(definedType.reference().isResolved());
    }

    @Test
    public void testLink_DefinedType_ReferenceToEnumFile() {
        FileMeta enumMeta = new FileMeta("order", "Status.fld", "order/Status.fld");
        FileMeta refMeta = new FileMeta("order", "Order.fld", "order/Order.fld");

        EnumFile enumFile = new EnumFile("Status", List.of("ACTIVE"), Range.of(1, 1), enumMeta);
        context.addEnum(enumFile, "order");

        com.flowaid.core.dsl.model.type.DefinedType definedType =
                new com.flowaid.core.dsl.model.type.DefinedType("Status", Range.of(1, 1), refMeta);

        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        SymbolTable childScope = moduleScope.createChildScope("SomeScope");
        moduleScope.define("Status", enumFile);

        linkingPass.link(definedType, childScope);

        assertTrue(definedType.reference().isResolved());
    }

    @Test
    public void testLink_DefinedType_Unresolved() {
        FileMeta refMeta = new FileMeta("order", "Order.fld", "order/Order.fld");

        com.flowaid.core.dsl.model.type.DefinedType definedType =
                new com.flowaid.core.dsl.model.type.DefinedType("NonExistent", Range.of(1, 1), refMeta);

        context.ensureModuleScope("order");
        SymbolTable moduleScope = context.getModuleScope("order");
        SymbolTable childScope = moduleScope.createChildScope("SomeScope");

        linkingPass.link(definedType, childScope);

        assertFalse(definedType.reference().isResolved());
    }
}