package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.component.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 路径变量校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>Endpoint 路径中的 {param} 占位符必须有对应的 @PathVariable 参数</li>
 * </ul>
 *
 * <h2>示例</h2>
 * <pre>
 *     // 正确：路径变量有对应的参数
 *     endpoint GET /users/{id} : User
 *     // 参数: id: @PathVariable Long
 *
 *     // 错误：路径变量没有对应的参数
 *     endpoint GET /users/{id} : User
 *     // 参数: name: String
 * </pre>
 */
public class PathVariableValidator implements Validator {

    @Override
    public String name() {
        return "PathVariableValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.PathAnalyzed e) {
            validate(e.path(), e.pathVariables(), context);
        }
    }

    private void validate(Path path, List<Parameter> pathVariables, ValidatingContext context) {
        if (path == null) {
            return;
        }

        Set<String> pathVarNames = path.segments().stream()
                .filter(PathSegment::isVariable)
                .map(PathSegment::value)
                .collect(Collectors.toSet());

        Set<String> paramNames = pathVariables.stream()
                .map(Parameter::identifier)
                .collect(Collectors.toSet());

        for (String pathVar : pathVarNames) {
            if (!paramNames.contains(pathVar)) {
                context.addError(
                        "Path variable '" + pathVar + "' has no corresponding @PathVariable parameter",
                        path.range(),
                        context.getFilename(path.filePath())
                );
            }
        }
    }
}