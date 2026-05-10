package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.model.definition.*;

import java.util.Map;

/**
 * 文件名匹配校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>模块名必须与文件名、路径名一致</li>
 *   <li>文件名必须与文件内定义的 identifier 一致</li>
 *   <li>特定文件类型的 identifier 必须带有正确的后缀</li>
 * </ul>
 */
public class NamingValidator implements Validator {

    private static final Map<Class<? extends FlowaidFile>, String> SUFFIX_RULES = Map.of(
            ServiceFile.class, "Service",
            ControllerFile.class, "Controller"
    );

    @Override
    public String name() {
        return "NamingValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.ModuleVisited e) {
            validateModuleFileName(e.module(), context);
        } else if (event instanceof ValidatingEvent.EntityVisited e) {
            validateFileName(e.entity(), context, EntityFile.class);
        } else if (event instanceof ValidatingEvent.EnumVisited e) {
            validateFileName(e.enum_(), context, EnumFile.class);
        } else if (event instanceof ValidatingEvent.ServiceVisited e) {
            validateFileName(e.service(), context, ServiceFile.class);
        } else if (event instanceof ValidatingEvent.ComponentVisited e) {
            validateFileName(e.component(), context, ComponentFile.class);
        } else if (event instanceof ValidatingEvent.UtilVisited e) {
            validateFileName(e.util(), context, UtilFile.class);
        } else if (event instanceof ValidatingEvent.ControllerVisited e) {
            validateFileName(e.controller(), context, ControllerFile.class);
        }
    }

    private void validateModuleFileName(ModuleFile module, ValidatingContext context) {
        String identifier = module.identifier();
        String moduleName = module.fileMeta().moduleName();
        String relativePath = module.fileMeta().relativePath();
        String pathFolderName = relativePath.split("/")[1];

        if (!pathFolderName.equals(identifier)) {
            context.addWarning(
                    "relativePath folder name inconsistent with ModuleFile identifier:" +
                            "folder name is '" + pathFolderName + "', " +
                            "but identifier is '" + identifier + "'",
                    module.range(),
                    module.fileMeta()
            );
        }

        if (!moduleName.equals(identifier)) {
            context.addWarning(
                    "moduleName inconsistent with ModuleFile identifier:" +
                            "moduleName is '" + moduleName + "', " +
                            "but identifier is '" + identifier + "'",
                    module.range(),
                    module.fileMeta()
            );
        }

        validateFileName(module, context, ModuleFile.class);
    }

    private <T extends FlowaidFile> void validateFileName(T file, ValidatingContext context, Class<T> clazz) {
        String actualFileName = file.fileMeta().fileName();
        int dotIndex = actualFileName.lastIndexOf('.');
        if (dotIndex > 0) {
            actualFileName = actualFileName.substring(0, dotIndex);
        }
        String identifier = file.identifier();

        if (!actualFileName.equals(identifier)) {
            context.addError(
                    "Actual file name inconsistent with " + clazz.getSimpleName() + " name:" +
                            "actual file name is '" + actualFileName + "', " +
                            "but definition file name is '" + identifier + "'",
                    file.range(),
                    file.fileMeta()
            );
        }

        validateSuffix(file, context, clazz);
    }

    private <T extends FlowaidFile> void validateSuffix(T file, ValidatingContext context, Class<T> clazz) {
        String expectedSuffix = SUFFIX_RULES.get(clazz);
        if (expectedSuffix == null) {
            return;
        }

        String identifier = file.identifier();
        if (!identifier.endsWith(expectedSuffix)) {
            context.addError(
                    clazz.getSimpleName() + " name must end with '" + expectedSuffix + "':" +
                            "actual name is '" + identifier + "'",
                    file.range(),
                    file.fileMeta()
            );
        }
    }
}