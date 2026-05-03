package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.component.CallReference;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.definition.UtilFile;

/**
 * Util 调用校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>Util 类只能调用其他 Util 类的方法</li>
 *   <li>不能调用 Service 类的方法</li>
 * </ul>
 *
 * <h2>示例</h2>
 * <pre>
 *     // 正确：Util 调用 Util
 *     util IdGenerator {
 *         method generate(): String {
 *             calls: [ StringUtils.isEmpty ]
 *         }
 *     }
 *
 *     // 错误：Util 调用 Service
 *     util IdGenerator {
 *         method generate(): String {
 *             calls: [ UserService.getName ]  // 不允许
 *         }
 *     }
 * </pre>
 */
public class UtilCallsValidator implements Validator {

    @Override
    public String name() {
        return "UtilCallsValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.UtilVisited e) {
            validateUtilCalls(e.util(), context);
        }
    }

    private void validateUtilCalls(UtilFile util, ValidatingContext context) {
        for (var method : util.methods()) {
            for (CallReference call : method.callReferenceList()) {
                if (call.file().isResolved() && !(call.file().target() instanceof UtilFile)) {
                    context.addWarning(
                            "Util '" + util.identifier() + "' should not call a stateful component '" +
                                    call.file().rawText() + "'",
                            call.range(),
                            context.getFilename(call.filePath())
                    );
                }
            }
        }
    }
}