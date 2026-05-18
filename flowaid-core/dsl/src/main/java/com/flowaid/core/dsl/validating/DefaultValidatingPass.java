package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;

import java.util.ArrayList;
import java.util.List;

/**
 * 校验 Pass 默认实现。
 *
 * <h2>职责</h2>
 * <ul>
 *   <li>遍历所有已解析的模块和文件</li>
 *   <li>发射各类校验事件</li>
 *   <li>管理校验器注册</li>
 * </ul>
 *
 * <h2>校验流程</h2>
 * <pre>
 *     ModuleContext
 *          │
 *          ▼
 *     遍历所有 Module
 *          │
 *          ▼
 *     对每个文件发射 Visited 事件
 *          │
 *          ▼
 *     对子节点发射分析事件
 * </pre>
 */
public class DefaultValidatingPass implements ValidatingPass {

    private final ModuleContext moduleContext;
    private final ValidatingContext validatingContext;
    private final ValidatingDispatcher dispatcher;
    private final List<Validator> validators;

    DefaultValidatingPass(ModuleContext moduleContext) {
        this.moduleContext = moduleContext;
        this.validatingContext = new ValidatingContext(moduleContext);
        this.dispatcher = new ValidatingDispatcher();
        this.validators = new ArrayList<>();
        registerDefaultValidators();
    }

    /**
     * 注册默认校验器及其关注的事件
     */
    private void registerDefaultValidators() {
        NamingValidator namingValidator = new NamingValidator(); // 模块名/文件名校验
        register(namingValidator,
                ValidatingEvent.ModuleVisited.class,
                ValidatingEvent.EntityVisited.class,
                ValidatingEvent.EnumVisited.class,
                ValidatingEvent.ServiceVisited.class,
                ValidatingEvent.ComponentVisited.class,
                ValidatingEvent.UtilVisited.class,
                ValidatingEvent.ControllerVisited.class
        );

        FilePathValidator filePathValidator = new FilePathValidator(); // 文件路径校验
        register(filePathValidator,
                ValidatingEvent.ModuleVisited.class,
                ValidatingEvent.EntityVisited.class,
                ValidatingEvent.EnumVisited.class,
                ValidatingEvent.ServiceVisited.class,
                ValidatingEvent.ComponentVisited.class,
                ValidatingEvent.UtilVisited.class,
                ValidatingEvent.ControllerVisited.class
        );

        DefaultValueTypeValidator defaultValueTypeValidator = new DefaultValueTypeValidator(); // 默认值格式校验
        register(defaultValueTypeValidator, ValidatingEvent.DefaultValueAnalyzed.class);

        DuplicateDefinitionValidator duplicateDefinitionValidator = new DuplicateDefinitionValidator(); // 重复定义校验
        register(duplicateDefinitionValidator,
                ValidatingEvent.EntityVisited.class, // 实体字段重复
                ValidatingEvent.EnumVisited.class, // 枚举值重复
                ValidatingEvent.ModuleVisited.class, // 模块数组重复
                ValidatingEvent.CallsAnalyzed.class, // Calls数组重复
                ValidatingEvent.MethodVisited.class, // 方法参数字段重复
                ValidatingEvent.EndpointVisited.class, // 端点参数字段重复
                ValidatingEvent.ServiceVisited.class, // 服务方法重复
                ValidatingEvent.ComponentVisited.class, // 组件方法重复
                ValidatingEvent.UtilVisited.class, // 工具方法重复
                ValidatingEvent.ControllerVisited.class // 控制器端点重复
        );

        PathVariableValidator pathVariableValidator = new PathVariableValidator(); // 路径参数匹配校验
        register(pathVariableValidator, ValidatingEvent.PathAnalyzed.class);

        DelegatesValidator delegatesValidator = new DelegatesValidator(); // 委托参数校验
        register(delegatesValidator, ValidatingEvent.DelegatesAnalyzed.class);

        UtilCallsValidator utilCallsValidator = new UtilCallsValidator(); // 工具类调用校验
        register(utilCallsValidator, ValidatingEvent.UtilVisited.class);

        UndeclaredFileValidator undeclaredFileValidator = new UndeclaredFileValidator();
        register(undeclaredFileValidator, ValidatingEvent.ModuleVisited.class);

        UnresolvedReferenceValidator unresolvedReferenceValidator = new UnresolvedReferenceValidator();
        register(unresolvedReferenceValidator, ValidatingEvent.NodeVisited.class);
    }

    /**
     * 添加校验器
     */
    public void addValidator(Validator validator) {
        validators.add(validator);
    }

    /**
     * 注册校验器及其关注的事件类型
     */
    @SafeVarargs
    private void register(Validator validator, Class<? extends ValidatingEvent>... eventTypes) {
        validators.add(validator);
        for (Class<? extends ValidatingEvent> eventType : eventTypes) {
            dispatcher.register(eventType, validator);
        }
    }

    @Override
    public void validate() {
        for (ModuleFile module : moduleContext.allModules().values()) {
            visitModule(module);
        }
    }

    @Override
    public List<Diagnostic> getDiagnostics() {
        return validatingContext.diagnostics();
    }

    /**
     * 访问模块
     */
    private void visitModule(ModuleFile module) {
        validatingContext.setCurrentNode(module);
        String moduleName = module.identifier();
        validatingContext.setCurrentModule(moduleName);
        dispatcher.dispatch(new ValidatingEvent.ModuleVisited(module, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(module, validatingContext));

        for (var entityRef : module.entities()) {
            if (entityRef.isResolved() && entityRef.target() instanceof EntityFile entity) {
                visitEntity(entity);
            } else {
                moduleContext.getEntity(entityRef.rawText(), moduleName)
                        .ifPresent(this::visitEntity);
            }
        }

        for (var serviceRef : module.services()) {
            if (serviceRef.isResolved()) {
                visitService(serviceRef.target());
            }
        }

        for (var controllerRef : module.controllers()) {
            if (controllerRef.isResolved()) {
                visitController(controllerRef.target());
            }
        }

        for (var utilRef : module.utils()) {
            if (utilRef.isResolved()) {
                visitUtil(utilRef.target());
            }
        }

        for (var componentRef : module.components()) {
            if (componentRef.isResolved()) {
                visitComponent(componentRef.target());
            }
        }

    }

    /**
     * 访问实体
     */
    private void visitEntity(EntityFile entity) {
        validatingContext.setCurrentNode(entity);
        dispatcher.dispatch(new ValidatingEvent.EntityVisited(entity, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(entity, validatingContext));

        for (FieldDeclaration field : entity.entityBody()) {
            validatingContext.setCurrentNode(field);
            dispatcher.dispatch(new ValidatingEvent.FieldVisited(field, entity, validatingContext));

            field.defaultValue().ifPresent(literal -> {
                dispatcher.dispatch(new ValidatingEvent.DefaultValueAnalyzed(literal, field.type(), validatingContext));
            });
        }
    }

    /**
     * 访问服务
     */
    private void visitService(ServiceFile service) {
        validatingContext.setCurrentNode(service);
        dispatcher.dispatch(new ValidatingEvent.ServiceVisited(service, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(service, validatingContext));

        for (MethodDeclaration method : service.methods()) {
            visitMethod(method, service);
        }
    }

    /**
     * 访问控制器
     */
    private void visitController(ControllerFile controller) {
        validatingContext.setCurrentNode(controller);
        dispatcher.dispatch(new ValidatingEvent.ControllerVisited(controller, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(controller, validatingContext));

        for (EndpointDeclaration endpoint : controller.endpoints()) {
            visitEndpoint(endpoint, controller);
        }
    }

    /**
     * 访问枚举
     */
    private void visitEnum(EnumFile enumFile) {
        validatingContext.setCurrentNode(enumFile);
        dispatcher.dispatch(new ValidatingEvent.EnumVisited(enumFile, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(enumFile, validatingContext));
    }

    /**
     * 访问工具类
     */
    private void visitUtil(UtilFile util) {
        validatingContext.setCurrentNode(util);
        dispatcher.dispatch(new ValidatingEvent.UtilVisited(util, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(util, validatingContext));

        for (MethodDeclaration method : util.methods()) {
            visitMethod(method, util);
        }
    }

    /**
     * 访问组件
     */
    private void visitComponent(ComponentFile component) {
        validatingContext.setCurrentNode(component);
        dispatcher.dispatch(new ValidatingEvent.ComponentVisited(component, validatingContext));
        dispatcher.dispatch(new ValidatingEvent.NodeVisited(component, validatingContext));

        for (MethodDeclaration method : component.methods()) {
            visitMethod(method, component);
        }
    }

    /**
     * 访问方法
     */
    private void visitMethod(MethodDeclaration method, FlowaidFile owner) {
        validatingContext.setCurrentNode(method);
        dispatcher.dispatch(new ValidatingEvent.MethodVisited(method, owner, validatingContext));

        List<CallReference> calls = method.callReferenceList();
        if (!calls.isEmpty()) {
            dispatcher.dispatch(new ValidatingEvent.CallsAnalyzed(calls, validatingContext));
        }

        for (Parameter param : method.parameterList()) {
            validatingContext.setCurrentNode(param);
            param.defaultValue().ifPresent(literal -> {
                dispatcher.dispatch(new ValidatingEvent.DefaultValueAnalyzed(literal, param.parameterType(), validatingContext));
            });
        }
    }

    /**
     * 访问端点
     */
    private void visitEndpoint(EndpointDeclaration endpoint, ControllerFile owner) {
        validatingContext.setCurrentNode(endpoint);
        dispatcher.dispatch(new ValidatingEvent.EndpointVisited(endpoint, owner, validatingContext));

        List<Parameter> pathVariables = endpoint.parameterList().stream()
                .filter(p -> p.parameterAnnotation().isPresent() &&
                        p.parameterAnnotation().get() == ParameterAnnotation.PATH_VARIABLE)
                .toList();
        dispatcher.dispatch(new ValidatingEvent.PathAnalyzed(endpoint.path(), pathVariables, validatingContext));

        endpoint.delegates().ifPresent(delegates -> {
            dispatcher.dispatch(new ValidatingEvent.DelegatesAnalyzed(delegates, validatingContext));
        });
    }
}