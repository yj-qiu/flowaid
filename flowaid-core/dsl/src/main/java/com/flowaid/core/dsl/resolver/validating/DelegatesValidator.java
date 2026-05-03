package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.dsl.model.type.*;

import java.util.List;

/**
 * 委托校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>Endpoint delegates 的方法参数必须与 Endpoint 自身参数匹配</li>
 *   <li>参数数量必须一致</li>
 *   <li>参数类型必须一致</li>
 * </ul>
 *
 * <h2>示例</h2>
 * <pre>
 *     // 正确：参数匹配
 *     endpoint GET /users/{id} : User
 *     delegates: UserService.getUser
 *
 *     // 错误：参数数量不匹配
 *     endpoint GET /users/{id} : User
 *     delegates: UserService.getUserWithName  // 方法需要两个参数
 * </pre>
 */
public class DelegatesValidator implements Validator {

    @Override
    public String name() {
        return "DelegatesValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.DelegatesAnalyzed e) {
            validate(e.delegates(), context);
        }
    }

    private void validate(Delegates delegates, ValidatingContext context) {
        if (delegates == null || !delegates.service().isResolved() || !delegates.method().isResolved()) {
            return;
        }

        MethodDeclaration delegateMethod = delegates.method().target();
        EndpointDeclaration endpoint = findParentEndpoint(context);

        // 检验入参
        List<Parameter> endpointParams = endpoint.parameterList();
        List<Parameter> methodParams = delegateMethod.parameterList();

        // 检验数量
        if (endpointParams.size() != methodParams.size()) {
            context.addError(
                    "Delegate method parameter count mismatch: endpoint has " +
                            endpointParams.size() + " parameters, but delegate method has " + methodParams.size(),
                    delegates.range(),
                    context.getFilename(delegates.filePath())
            );
            return;
        }

        // 一一对应
        for (int i = 0; i < endpointParams.size(); i++) {
            Parameter ep = endpointParams.get(i);
            Parameter mp = methodParams.get(i);

            if (!typesMatch(ep.parameterType(), mp.parameterType())) {
                context.addError(
                        "Delegate method parameter type mismatch at position " + i +
                                ": endpoint parameter type is " + ep.parameterType().getTypeName() +
                                ", but delegate method parameter type is " + mp.parameterType().getTypeName(),
                        delegates.range(),
                        context.getFilename(delegates.filePath())
                );
            }
        }

        // 检验返回值
        Type endpointReturnType = endpoint.returnType();
        Type methodReturnType = delegateMethod.returnType();

        if (!typesMatch(endpointReturnType, methodReturnType)) {
            context.addError("Delegate method return type mismatch" +
                            ": endpoint return type is " + endpointReturnType.getTypeName() +
                            ", but delegate method return type is " + methodReturnType.getTypeName(),
                    delegates.range(),
                    context.getFilename(delegates.filePath())
            );
        }
    }

    private EndpointDeclaration findParentEndpoint(ValidatingContext context) {
        if (context.currentNode() instanceof EndpointDeclaration) {
            return (EndpointDeclaration) context.currentNode();
        }
        throw new IllegalStateException("endpoint not found");
    }

    private boolean typesMatch(Type a, Type b) {
        if (a == null || b == null) {
            return true;
        }

        String typeNameA = a.getTypeName();
        String typeNameB = b.getTypeName();

        return typeNameA.equals(typeNameB);
    }
}