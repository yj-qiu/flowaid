package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.FlowaidFile;
import com.flowaid.core.engine.FileType;
import com.flowaid.core.engine.GenerationException;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.StringUtils;
import com.flowaid.core.engine.util.TypeUtils;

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
        String subPackage = resolveSubPackage(callRef.file());

        String importPath = basePackage + "." + callModuleName + "." + subPackage + "." + callFileName;
        TypeData typeData = new TypeData(callFileName, importPath);
        String variableName = StringUtils.toCamelCase(callFileName);
        return new DependencyData(typeData, variableName);
    }

    private String resolveSubPackage(Reference<FlowaidFile> fileRef) {
        FileType fileType = TypeUtils.resolveFileType(fileRef);
        if (fileType == null) {
            throw new GenerationException("Unknown sub package for file: " + fileRef.rawText());
        }
        return switch (fileType) {
            case SERVICE -> "service";
            case COMPONENT -> "component";
            default -> throw new GenerationException("Unknown sub package for file: " + fileRef.rawText());
        };
    }
}
