package com.flowaid.core.engine.generator;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.dsl.model.definition.ServiceFile;

public class CodeGenerator {

    private final TemplateRenderer renderer;
    private final ModuleContext moduleContext;
    private final String basePackage;

    public CodeGenerator(ModuleContext moduleContext, String basePackage) {
        this.renderer = new TemplateRenderer();
        this.moduleContext = moduleContext;
        this.basePackage = basePackage;
    }

    public String generateServiceImpl(String moduleName, String serviceName) {
        ServiceFile service = moduleContext.getService(serviceName, moduleName)
            .orElseThrow(() -> new IllegalArgumentException("Service not found: " + moduleName + "." + serviceName));

        var adapter = new ServiceImplAdapter(basePackage, moduleName);
        var data = adapter.adapt(service);
        return renderer.render("serviceImpl.ftl", data);
    }

    public String generateController(String moduleName, String controllerName) {
        ControllerFile controller = moduleContext.getController(controllerName, moduleName)
            .orElseThrow(() -> new IllegalArgumentException("Controller not found: " + moduleName + "." + controllerName));

        var adapter = new ControllerAdapter(basePackage, moduleName);
        var data = adapter.adapt(controller);
        return renderer.render("controller.ftl", data);
    }
}