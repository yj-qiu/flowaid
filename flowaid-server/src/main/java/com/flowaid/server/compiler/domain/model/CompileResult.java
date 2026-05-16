package com.flowaid.server.compiler.domain.model;

import java.util.List;

public record CompileResult(
        boolean success,
        List<String> modules,
        List<String> services,
        List<String> controllers,
        List<String> entities,
        List<String> enums,
        List<String> utils,
        List<String> components,
        List<DiagnosticInfo> diagnostics
) {
    public static CompileResult success(
            List<String> modules,
            List<String> services,
            List<String> controllers,
            List<String> entities,
            List<String> enums,
            List<String> utils,
            List<String> components,
            List<DiagnosticInfo> diagnostics
    ) {
        return new CompileResult(true,  modules, services, controllers, entities, enums, utils, components, diagnostics);
    }

    public static CompileResult failed(List<DiagnosticInfo> diagnostics) {
        return new CompileResult(false, null, null, null, null, null, null, null, diagnostics);
    }
}