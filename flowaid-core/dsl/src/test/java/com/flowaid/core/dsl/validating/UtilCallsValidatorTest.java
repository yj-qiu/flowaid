package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.definition.UtilFile;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class UtilCallsValidatorTest {

    private UtilCallsValidator validator;
    private ValidatingContext context;
    private FileMeta fileMeta;

    @Before
    public void setUp() {
        validator = new UtilCallsValidator();
        context = new ValidatingContext(new ModuleContext());
        fileMeta = new FileMeta("order", "OrderUtil.fld", "order/OrderUtil.fld");
    }

    @Test
    public void testName() {
        assertEquals("UtilCallsValidator", validator.name());
    }

    @Test
    public void testValidate_UtilCallingUtil() {
        FileMeta utilMeta = new FileMeta("order", "OrderUtil.fld", "order/OrderUtil.fld");
        FileMeta stringUtilMeta = new FileMeta("order", "StringUtil.fld", "order/StringUtil.fld");

        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), utilMeta);
        Parameter param = new Parameter(null, "str", stringType, null, Range.of(1, 1), utilMeta);
        MethodDeclaration method = new MethodDeclaration("trim", List.of(param), stringType, null, null, List.of(), Range.of(1, 1), utilMeta);

        UtilFile stringUtil = new UtilFile("StringUtil", null, null, List.of(method), Range.of(1, 1), utilMeta);
        Reference stringUtilRef = Reference.single("StringUtil", stringUtilMeta, Range.of(1, 1), UtilFile.class);
        stringUtilRef.resolve(stringUtil);

        Reference methodRef = Reference.single("trim", utilMeta, Range.of(1, 1), MethodDeclaration.class);
        methodRef.resolve(method);

        CallReference call = new CallReference(null, stringUtilRef, methodRef, Range.of(1, 1), utilMeta);
        MethodDeclaration callingMethod = new MethodDeclaration("clean", List.of(), stringType, null, null, List.of(call), Range.of(1, 1), utilMeta);

        UtilFile util = new UtilFile("OrderUtil", null, null, List.of(callingMethod), Range.of(1, 1), utilMeta);

        validator.onEvent(new ValidatingEvent.UtilVisited(util, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }

    @Test
    public void testValidate_UtilCallingService() {
        FileMeta utilMeta = new FileMeta("order", "OrderUtil.fld", "order/OrderUtil.fld");
        FileMeta serviceMeta = new FileMeta("order", "OrderService.fld", "order/OrderService.fld");

        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), utilMeta);
        MethodDeclaration method = new MethodDeclaration("getName", List.of(), stringType, null, null, List.of(), Range.of(1, 1), serviceMeta);

        ServiceFile service = new ServiceFile("OrderService", null, null, List.of(), Range.of(1, 1), serviceMeta);
        Reference serviceRef = Reference.single("OrderService", serviceMeta, Range.of(1, 1), ServiceFile.class);
        serviceRef.resolve(service);

        Reference methodRef = Reference.single("getName", serviceMeta, Range.of(1, 1), MethodDeclaration.class);
        methodRef.resolve(method);

        CallReference call = new CallReference(null, serviceRef, methodRef, Range.of(1, 1), utilMeta);
        MethodDeclaration callingMethod = new MethodDeclaration("getUserName", List.of(), stringType, null, null, List.of(call), Range.of(1, 1), utilMeta);

        UtilFile util = new UtilFile("OrderUtil", null, null, List.of(callingMethod), Range.of(1, 1), utilMeta);

        validator.onEvent(new ValidatingEvent.UtilVisited(util, context), context);

        assertEquals(1, context.diagnostics().size());
        assertTrue(context.diagnostics().get(0).message().contains("should not call a stateful component"));
    }

    @Test
    public void testValidate_UnresolvedCall() {
        FileMeta utilMeta = new FileMeta("order", "OrderUtil.fld", "order/OrderUtil.fld");
        PrimitiveType stringType = new PrimitiveType("String", Range.of(1, 1), utilMeta);

        Reference unresolvedRef = Reference.single("SomeService", utilMeta, Range.of(1, 1), ServiceFile.class);
        Reference methodRef = Reference.single("getName", utilMeta, Range.of(1, 1), MethodDeclaration.class);

        CallReference call = new CallReference(null, unresolvedRef, methodRef, Range.of(1, 1), utilMeta);
        MethodDeclaration callingMethod = new MethodDeclaration("getUserName", List.of(), stringType, null, null, List.of(call), Range.of(1, 1), utilMeta);

        UtilFile util = new UtilFile("OrderUtil", null, null, List.of(callingMethod), Range.of(1, 1), utilMeta);

        validator.onEvent(new ValidatingEvent.UtilVisited(util, context), context);

        assertTrue(context.diagnostics().isEmpty());
    }
}