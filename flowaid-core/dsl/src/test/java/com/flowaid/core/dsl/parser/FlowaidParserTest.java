package com.flowaid.core.dsl.parser;

import com.flowaid.core.dsl.parser.util.TestDslHelper;
import org.junit.Test;

public class FlowaidParserTest {

    @Test
    public void testModuleFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/module/module_full.module", "module_full");
    }

    @Test
    public void testModuleMinimal() {
        TestDslHelper.assertSuccessFile("dsl/valid/module/module_minimal.module", "module_minimal");
    }

    @Test
    public void testModuleEmptyLists() {
        TestDslHelper.assertSuccessFile("dsl/valid/module/module_empty_lists.module", "module_empty_lists");
    }

    @Test
    public void testServiceFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/service/service_full.fld", "service_full");
    }

    @Test
    public void testServiceExtends() {
        TestDslHelper.assertSuccessFile("dsl/valid/service/service_extends.fld", "service_extends");
    }

    @Test
    public void testServiceBusinessCalls() {
        TestDslHelper.assertSuccessFile("dsl/valid/service/service_business_calls.fld", "service_business_calls");
    }

    @Test
    public void testServiceInlineType() {
        TestDslHelper.assertSuccessFile("dsl/valid/service/service_inline_type.fld", "service_inline_type");
    }

    @Test
    public void testControllerFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/controller/controller_full.fld", "controller_full");
    }

    @Test
    public void testControllerNoEndpoint() {
        TestDslHelper.assertSuccessFile("dsl/valid/controller/controller_no_endpoint.fld", "controller_no_endpoint");
    }

    @Test
    public void testControllerEndpointNoBlock() {
        TestDslHelper.assertSuccessFile("dsl/valid/controller/controller_endpoint_no_block.fld", "controller_endpoint_no_block");
    }

    @Test
    public void testEntityFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/entity/entity_full.fld", "entity_full");
    }

    @Test
    public void testEntityInline() {
        TestDslHelper.assertSuccessFile("dsl/valid/entity/entity_inline.fld", "entity_inline");
    }

    @Test
    public void testEntityFieldDefault() {
        TestDslHelper.assertSuccessFile("dsl/valid/entity/entity_field_default.fld", "entity_field_default");
    }

    @Test
    public void testEntityFieldAdvancedDefault() {
        TestDslHelper.assertSuccessFile("dsl/valid/entity/entity_field_advanced_default.fld", "entity_field_advanced_default");
    }

    @Test
    public void testEntityInlineEnum() {
        TestDslHelper.assertSuccessFile("dsl/valid/entity/entity_inline_enum.fld", "entity_inline_enum");
    }

    @Test
    public void testEntityEmpty() {
        TestDslHelper.assertSuccessFile("dsl/valid/entity/entity_empty.fld", "entity_empty");
    }

    @Test
    public void testEnumFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/enum/enum_full.fld", "enum_full");
    }

    @Test
    public void testEnumSingle() {
        TestDslHelper.assertSuccessFile("dsl/valid/enum/enum_single.fld", "enum_single");
    }

    @Test
    public void testEnumEmpty() {
        TestDslHelper.assertSuccessFile("dsl/valid/enum/enum_empty.fld", "enum_empty");
    }

    @Test
    public void testUtilFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/util/util_full.fld", "util_full");
    }

    @Test
    public void testUtilExtends() {
        TestDslHelper.assertSuccessFile("dsl/valid/util/util_extends.fld", "util_extends");
    }

    @Test
    public void testComponentFull() {
        TestDslHelper.assertSuccessFile("dsl/valid/component/component_full.fld", "component_full");
    }

    @Test
    public void testComponentExtends() {
        TestDslHelper.assertSuccessFile("dsl/valid/component/component_extends.fld", "component_extends");
    }

    @Test
    public void testEndpointAllAnnotations() {
        TestDslHelper.assertSuccessFile("dsl/valid/endpoint/endpoint_all_annotations.fld", "endpoint_all_annotations");
    }

    @Test
    public void testEndpointDefaultValues() {
        TestDslHelper.assertSuccessFile("dsl/valid/endpoint/endpoint_default_values.fld", "endpoint_default_values");
    }

    @Test
    public void testEndpointPathVars() {
        TestDslHelper.assertSuccessFile("dsl/valid/endpoint/endpoint_path_vars.fld", "endpoint_path_vars");
    }

    @Test
    public void testTypePrimitive() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_primitive.fld", "type_primitive");
    }

    @Test
    public void testTypeEntityRef() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_entity_ref.fld", "type_entity_ref");
    }

    @Test
    public void testTypeEnumRef() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_enum_ref.fld", "type_enum_ref");
    }

    @Test
    public void testTypeList() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_list.fld", "type_list");
    }

    @Test
    public void testTypeSet() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_set.fld", "type_set");
    }

    @Test
    public void testTypeMap() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_map.fld", "type_map");
    }

    @Test
    public void testTypeNested() {
        TestDslHelper.assertSuccessFile("dsl/valid/type/type_nested.fld", "type_nested");
    }

    @Test
    public void testErrDuplicateProperty() {
        TestDslHelper.assertFailFile("dsl/invalid/syntax_error/err_duplicate_property.module", "err_duplicate_property");
    }

    @Test
    public void testErrMissingSemicolon() {
        TestDslHelper.assertFailFile("dsl/invalid/syntax_error/err_missing_semicolon.fld", "err_missing_semicolon");
    }

    @Test
    public void testErrWildcardNotAllowed() {
        TestDslHelper.assertFailFile("dsl/invalid/syntax_error/err_wildcard_not_allowed.fld", "err_wildcard_not_allowed");
    }

    @Test
    public void testErrInvalidIdentifier() {
        TestDslHelper.assertFailFile("dsl/invalid/syntax_error/err_invalid_identifier.fld", "err_invalid_identifier");
    }
}