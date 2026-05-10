package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import com.flowaid.core.dsl.model.type.*;

import java.util.List;

public class TestDslFactory {

    private static final FileMeta TEST_FILE_META = new FileMeta("testModule", "test.fld", "test/test.fld");
    private static final Range TEST_RANGE = Range.of(1, 0);

    public static PrimitiveType primitiveType(String name) {
        return new PrimitiveType(name, TEST_RANGE, TEST_FILE_META);
    }

    public static VoidType voidType() {
        return new VoidType(TEST_RANGE, TEST_FILE_META);
    }

    public static EntityType entityType(String identifier) {
        return new EntityType(identifier, TEST_RANGE, TEST_FILE_META);
    }

    public static EnumType enumType(String identifier) {
        return new EnumType(identifier, TEST_RANGE, TEST_FILE_META);
    }

    public static ListSetType listType(Type elementType) {
        return new ListSetType("List", elementType, TEST_RANGE, TEST_FILE_META);
    }

    public static MapType mapType(Type keyType, Type valueType) {
        return new MapType(keyType, valueType, TEST_RANGE, TEST_FILE_META);
    }

    public static FieldDeclaration field(String name, Type type) {
        return new FieldDeclaration(name, type, null, TEST_RANGE, TEST_FILE_META);
    }

    public static FieldDeclaration fieldWithDefault(String name, Type type, String defaultValue) {
        Literal literal = new Literal(null, "\"" + defaultValue + "\"", TEST_RANGE, TEST_FILE_META);
        return new FieldDeclaration(name, type, literal, TEST_RANGE, TEST_FILE_META);
    }

    public static Parameter parameter(String name, Type type) {
        return new Parameter(null, name, type, null, TEST_RANGE, TEST_FILE_META);
    }

    public static Parameter parameterWithAnnotation(ParameterAnnotation annotation, String name, Type type) {
        return new Parameter(annotation, name, type, null, TEST_RANGE, TEST_FILE_META);
    }

    public static MethodDeclaration method(String name, List<Parameter> params, Type returnType) {
        return new MethodDeclaration(name, params, returnType, null, null, List.of(), TEST_RANGE, TEST_FILE_META);
    }

    public static MethodDeclaration methodWithBusiness(String name, List<Parameter> params, Type returnType, String business) {
        Description desc = new Description("\"method description\"", TEST_RANGE, TEST_FILE_META);
        Business biz = new Business("\"" + business + "\"", TEST_RANGE, TEST_FILE_META);
        return new MethodDeclaration(name, params, returnType, desc, biz, List.of(), TEST_RANGE, TEST_FILE_META);
    }
}