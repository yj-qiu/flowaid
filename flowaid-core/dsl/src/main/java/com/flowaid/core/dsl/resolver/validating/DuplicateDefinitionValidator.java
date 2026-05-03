package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.dsl.model.definition.ModuleFile;

import java.util.*;

/**
 * 重复定义校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>Entity 内字段名不能重复</li>
 *   <li>Module 的数组属性（services/controllers/entities/utils/components）内不能重复</li>
 *   <li>Method 的 calls 数组内不能重复</li>
 * </ul>
 *
 * <h2>错误级别</h2>
 * <ul>
 *   <li>字段重复 - Warning</li>
 *   <li>数组元素重复 - Warning</li>
 * </ul>
 */
public class DuplicateDefinitionValidator implements Validator {

    private final Set<String> processedEntities = new HashSet<>();
    private final Set<String> processedEnums = new HashSet<>();
    private final Map<String, List<String>> moduleArrayElements = new HashMap<>();

    @Override
    public String name() {
        return "DuplicateDefinitionValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.EntityVisited e) {
            validateEntityFields(e.entity(), context);
        } else if (event instanceof ValidatingEvent.EnumVisited e) {
            validateEnumValues(e.enum_(), context);
        } else if (event instanceof ValidatingEvent.MethodVisited e) {
            validateParams(e.method().parameterList(), context);
        } else if (event instanceof ValidatingEvent.EndpointVisited e) {
            validateParams(e.endpoint().parameterList(), context);
        } else if (event instanceof ValidatingEvent.ModuleVisited e) {
            validateModuleArrays(e.module(), context);
        } else if (event instanceof ValidatingEvent.CallsAnalyzed e) {
            validateCallsArray(e.calls(), context);
        } else if (event instanceof ValidatingEvent.ServiceVisited e) {
            validateMethods(e.service().methods(), context);
        } else if (event instanceof ValidatingEvent.ComponentVisited e) {
            validateMethods(e.component().methods(), context);
        } else if (event instanceof ValidatingEvent.UtilVisited e) {
            validateMethods(e.util().methods(), context);
        } else if (event instanceof ValidatingEvent.ControllerVisited e) {
            validateEndpoints(e.controller().endpoints(), context);
        }
    }

    private void validateEntityFields(EntityFile entity, ValidatingContext context) {
        String moduleName = context.currentModule();
        String entityId = moduleName + "." + entity.identifier();
        if (processedEntities.contains(entityId)) {
            return;
        }
        processedEntities.add(entityId);

        Set<String> fieldNames = new HashSet<>();
        for (FieldDeclaration field : entity.entityBody()) {
            if (!fieldNames.add(field.identifier())) {
                context.addError(
                        "Duplicate field name '" + field.identifier() + "' in entity '" + entity.identifier() + "'",
                        field.range(),
                        context.getFilename(field.filePath())
                );
            }
        }
    }

    private void validateEnumValues(EnumFile enum_, ValidatingContext context) {
        String moduleName = context.currentModule();
        String enumId = moduleName + "." + enum_.identifier();
        if (processedEnums.contains(enumId)) {
            return;
        }
        processedEnums.add(enumId);

        Set<String> values = new HashSet<>();
        for (String value : enum_.enumBody()) {
            if (!values.add(value)) {
                context.addError(
                        "Duplicate enum value '" + value + "' in enum '" + enum_.identifier() + "'",
                        enum_.range(),
                        context.getFilename(enum_.filePath())
                );
            }
        }
    }

    private void validateParams(List<Parameter> params, ValidatingContext context) {
        Set<String> paramNames = new HashSet<>();
        for (var param : params) {
            if (!paramNames.add(param.identifier())) {
                context.addError(
                        "Duplicate param '" + param.identifier() + "'",
                        param.range(),
                        context.getFilename(param.filePath())
                );
            }
        }
    }

    private void validateModuleArrays(ModuleFile module, ValidatingContext context) {
        validateArrayNoDuplicate(module.services(), "services", context);
        validateArrayNoDuplicate(module.controllers(), "controllers", context);
        validateArrayNoDuplicate(module.entities(), "entities", context);
        validateArrayNoDuplicate(module.utils(), "utils", context);
        validateArrayNoDuplicate(module.components(), "components", context);
    }

    private <T extends FlowaidFile> void validateArrayNoDuplicate(List<Reference<T>> elements,
                                                                  String arrayName, ValidatingContext context) {
        Set<String> seen = new HashSet<>();
        for (var element : elements) {
            if (!seen.add(element.rawText())) {
                context.addWarning(
                        "Duplicate element '" + element.rawText() + "' in module." + arrayName,
                        element.range(),
                        context.getFilename(null)
                );
            }
        }
    }

    private void validateCallsArray(List<CallReference> calls, ValidatingContext context) {
        Set<String> seen = new HashSet<>();
        for (CallReference call : calls) {
            String key = call.module() != null
                    ? call.module().rawText() + "." + call.file().rawText() + "." + call.method().rawText()
                    : call.file().rawText() + "." + call.method().rawText();

            if (!seen.add(key)) {
                context.addWarning(
                        "Duplicate call reference '" + key + "'",
                        call.range(),
                        context.getFilename(call.filePath())
                );
            }
        }
    }

    private void validateMethods(List<MethodDeclaration> methods, ValidatingContext context) {
        Set<String> seen = new HashSet<>();
        for (MethodDeclaration method : methods) {
            String key = createMethodSignature(method);
            if (!seen.add(key)) {
                context.addError(
                        "Duplicate method definition '" + key + "'",
                        method.range(),
                        context.getFilename(method.filePath())
                );
            }
        }
    }

    private static String createMethodSignature(MethodDeclaration method) {
        StringBuilder signature = new StringBuilder();
        signature.append(method.identifier()).append("(");
        for (Parameter parameter : method.parameterList()) {
            signature.append(parameter.parameterType().getTypeName()).append(", ");
        }
        signature.delete(signature.length() - 2, signature.length());
        signature.append(")");
        return signature.toString();
    }

    private void validateEndpoints(List<EndpointDeclaration> endpoints, ValidatingContext context) {
        Set<String> seen = new HashSet<>();
        for (EndpointDeclaration endpoint : endpoints) {
            String key = endpoint.identifier();
            if (!seen.add(key)) {
                context.addError(
                        "Duplicate endpoint '" +  key + "'",
                        endpoint.range(),
                        context.getFilename(endpoint.filePath())
                );
            }
        }
    }
}