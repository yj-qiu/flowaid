package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.engine.FileType;
import com.flowaid.core.engine.GenerationException;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.StringUtils;

public class CallReferenceDependencyAdapter implements TemplateAdapter<CallReference, DependencyData> {

    private final AdapterRegistry registry;

    public CallReferenceDependencyAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public DependencyData adapt(String moduleName, CallReference callRef) {
        String callModuleName = callRef.module().rawText();
        String callFileName = callRef.file().rawText();

        String basePackage = registry.config().basePackage();
        String subPackage = resolveSubPackage(callFileName);

        String importPath = basePackage + "." + callModuleName + "." + subPackage + "." + callFileName;
        TypeData typeData = new TypeData(callFileName, importPath);
        String variableName = StringUtils.toCamelCase(callFileName);
        return new DependencyData(typeData, variableName);
    }

    private String resolveSubPackage(String fileName) {
        FileType fileType = StringUtils.resolveFileType(fileName);
        if (fileType == null) {
            throw new GenerationException("Unknown sub package for file: " + fileName);
        }
        return switch (fileType) {
            case SERVICE -> "service";
            case CONTROLLER -> "component";
            default -> throw new GenerationException("Unknown sub package for file: " + fileName);
        };
    }
}
