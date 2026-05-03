package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.type.Type;

import java.util.List;

/**
 * 校验事件定义。
 *
 * <h2>事件类型</h2>
 * <ul>
 *   <li>NodeVisited - 节点访问事件</li>
 *   <li>EntityVisited - Entity文件访问</li>
 *   <li>ServiceVisited - Service文件访问</li>
 *   <li>ControllerVisited - Controller文件访问</li>
 *   <li>UtilVisited - Util文件访问</li>
 *   <li>ComponentVisited - Component文件访问</li>
 *   <li>ModuleVisited - Module文件访问</li>
 *   <li>FieldVisited - 字段访问</li>
 *   <li>MethodVisited - 方法访问</li>
 *   <li>EndpointVisited - 端点访问</li>
 *   <li>PathAnalyzed - 路径分析完成</li>
 *   <li>DelegatesAnalyzed - 委托分析完成</li>
 *   <li>CallsAnalyzed - 调用列表分析完成</li>
 *   <li>DefaultValueAnalyzed - 默认值分析完成</li>
 * </ul>
 */
public sealed interface ValidatingEvent permits
        ValidatingEvent.NodeVisited,
        ValidatingEvent.EntityVisited,
        ValidatingEvent.ServiceVisited,
        ValidatingEvent.ControllerVisited,
        ValidatingEvent.EnumVisited,
        ValidatingEvent.UtilVisited,
        ValidatingEvent.ComponentVisited,
        ValidatingEvent.ModuleVisited,
        ValidatingEvent.FieldVisited,
        ValidatingEvent.MethodVisited,
        ValidatingEvent.EndpointVisited,
        ValidatingEvent.PathAnalyzed,
        ValidatingEvent.DelegatesAnalyzed,
        ValidatingEvent.CallsAnalyzed,
        ValidatingEvent.DefaultValueAnalyzed {

    ValidatingContext context();

    record NodeVisited(Node node, ValidatingContext context) implements ValidatingEvent {
    }

    record EntityVisited(EntityFile entity, ValidatingContext context) implements ValidatingEvent {
    }

    record ServiceVisited(ServiceFile service, ValidatingContext context) implements ValidatingEvent {
    }

    record ControllerVisited(ControllerFile controller, ValidatingContext context) implements ValidatingEvent {
    }

    record EnumVisited(EnumFile enum_, ValidatingContext context) implements ValidatingEvent {
    }

    record UtilVisited(UtilFile util, ValidatingContext context) implements ValidatingEvent {
    }

    record ComponentVisited(ComponentFile component, ValidatingContext context) implements ValidatingEvent {
    }

    record ModuleVisited(ModuleFile module, ValidatingContext context) implements ValidatingEvent {
    }

    record FieldVisited(FieldDeclaration field, EntityFile owner, ValidatingContext context) implements ValidatingEvent {
    }

    record MethodVisited(MethodDeclaration method, FlowaidFile owner, ValidatingContext context) implements ValidatingEvent {
    }

    record EndpointVisited(EndpointDeclaration endpoint, ControllerFile owner, ValidatingContext context) implements ValidatingEvent {
    }

    record PathAnalyzed(Path path, List<Parameter> pathVariables, ValidatingContext context) implements ValidatingEvent {
    }

    record DelegatesAnalyzed(Delegates delegates, ValidatingContext context) implements ValidatingEvent {
    }

    record CallsAnalyzed(List<CallReference> calls, ValidatingContext context) implements ValidatingEvent {
    }

    record DefaultValueAnalyzed(Literal literal, Type targetType, ValidatingContext context) implements ValidatingEvent {
    }
}