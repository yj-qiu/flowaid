package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.definition.*;

/**
 * 文件名匹配校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>Entity 文件名必须与文件内定义的 entity 名称一致</li>
 *   <li>Service 文件名必须与文件内定义的 service 名称一致</li>
 *   <li>Module 文件夹名必须与 module 文件内定义的 identifier 一致</li>
 * </ul>
 */
public class NamingValidator implements Validator {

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
        String directoryName = module.filePath().getParent().getFileName().toString();
        String moduleName = module.identifier();
        if (!directoryName.equals(moduleName)) {
            context.addWarning(
                    "Directory name inconsistent with ModuleFile name:" +
                            "directory name is '" + directoryName + "', " +
                            "but module name is '" + moduleName + "'",
                    module.range(),
                    context.getFilename(module.filePath())
            );
        }

        validateFileName(module, context, ModuleFile.class);
    }

    private <T extends FlowaidFile> void validateFileName(T file, ValidatingContext context, Class<T> clazz) {
        String actualFileName = file.filePath().getFileName().toString().split("\\.")[0];
        String definitionFileName = file.identifier();
        if (!actualFileName.equals(definitionFileName)) {
            context.addError(
                    "Actual file name inconsistent with " + clazz.getSimpleName() + " name:" +
                            "actual file name is '" + actualFileName + "', " +
                            "but definition file name is '" + definitionFileName + "'",
                    file.range(),
                    context.getFilename(file.filePath())
            );
        }
    }
}