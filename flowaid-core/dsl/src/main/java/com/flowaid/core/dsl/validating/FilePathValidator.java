package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.model.definition.*;

import java.util.Map;

public class FilePathValidator implements Validator {

    private static final Map<Class<? extends FlowaidFile>, String> PATH_SUFFIX_RULES = Map.of(
            EntityFile.class, "entities",
            EnumFile.class, "entities/enum",
            ServiceFile.class, "services",
            ControllerFile.class, "controllers",
            ComponentFile.class, "components",
            UtilFile.class, "utils"
    );

    private static final Map<String, String> ENTITY_SUBFOLDER_SUFFIX_MAP = Map.of(
            "requests", "Request",
            "responses", "Response"
    );

    @Override
    public String name() {
        return "FilePathValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.ModuleVisited e) {
            validateModulePath(e.module(), context);
        } else if (event instanceof ValidatingEvent.EntityVisited e) {
            validateEntityPath(e.entity(), context);
        } else if (event instanceof ValidatingEvent.EnumVisited e) {
            validateEnumPath(e.enum_(), context);
        } else if (event instanceof ValidatingEvent.ServiceVisited e) {
            validateFilePath(e.service(), context, ServiceFile.class);
        } else if (event instanceof ValidatingEvent.ComponentVisited e) {
            validateFilePath(e.component(), context, ComponentFile.class);
        } else if (event instanceof ValidatingEvent.UtilVisited e) {
            validateFilePath(e.util(), context, UtilFile.class);
        } else if (event instanceof ValidatingEvent.ControllerVisited e) {
            validateFilePath(e.controller(), context, ControllerFile.class);
        }
    }

    private void validateModulePath(ModuleFile module, ValidatingContext context) {
        String moduleName = module.fileMeta().moduleName();
        String relativePath = module.fileMeta().relativePath();
        String[] parts = relativePath.split("/");

        if (parts.length < 2) {
            context.addError(
                    "Module file path must be in format 'modules/{moduleName}/{fileName}.module':" +
                            "actual path is '" + relativePath + "'",
                    module.range(),
                    module.fileMeta()
            );
            return;
        }

        if (!parts[0].equals("modules")) {
            context.addError(
                    "Module file must be under 'modules' directory:" +
                            "actual path is '" + relativePath + "'",
                    module.range(),
                    module.fileMeta()
            );
        }

        if (!parts[1].equals(moduleName)) {
            context.addError(
                    "Module file folder name must match moduleName '" + moduleName + "':" +
                            "actual folder is '" + parts[1] + "'",
                    module.range(),
                    module.fileMeta()
            );
        }
    }

    private void validateEntityPath(EntityFile entity, ValidatingContext context) {
        String identifier = entity.identifier();
        String moduleName = entity.fileMeta().moduleName();
        String relativePath = entity.fileMeta().relativePath();
        String[] parts = relativePath.split("/");

        if (parts.length < 3) {
            context.addError(
                    "Entity file path must be in format 'modules/{moduleName}/entities/{fileName}.fld':" +
                            "actual path is '" + relativePath + "'",
                    entity.range(),
                    entity.fileMeta()
            );
            return;
        }

        String expectedPathPrefix = "modules/" + moduleName + "/entities";

        if (!relativePath.startsWith(expectedPathPrefix)) {
            context.addError(
                    "Entity file must be under '" + expectedPathPrefix + "':" +
                            "actual path is '" + relativePath + "'",
                    entity.range(),
                    entity.fileMeta()
            );
            return;
        }

        if (parts.length == 5) {
            String subFolder = parts[3];
            String expectedSuffix = ENTITY_SUBFOLDER_SUFFIX_MAP.get(subFolder);
            if (expectedSuffix == null) {
                context.addError(
                        "Unknown entity subfolder '" + subFolder + "'. Expected 'requests' or 'responses':" +
                                "actual path is '" + relativePath + "'",
                        entity.range(),
                        entity.fileMeta()
                );
                return;
            }

            if (!identifier.endsWith(expectedSuffix)) {
                context.addError(
                        "Entity in '" + subFolder + "' folder must end with '" + expectedSuffix + "':" +
                                "actual identifier is '" + identifier + "'",
                        entity.range(),
                        entity.fileMeta()
                );
            }
        }
    }

    private void validateEnumPath(EnumFile enumFile, ValidatingContext context) {
        String moduleName = enumFile.fileMeta().moduleName();
        String relativePath = enumFile.fileMeta().relativePath();

        String expectedPathPrefix = "modules/" + moduleName + "/entities/enum";

        if (!relativePath.startsWith(expectedPathPrefix)) {
            context.addError(
                    "Enum file must be under '" + expectedPathPrefix + "':" +
                            "actual path is '" + relativePath + "'",
                    enumFile.range(),
                    enumFile.fileMeta()
            );
        }
    }

    private <T extends FlowaidFile> void validateFilePath(T file, ValidatingContext context, Class<T> clazz) {
        String expectedSuffix = PATH_SUFFIX_RULES.get(clazz);
        if (expectedSuffix == null) {
            return;
        }

        String moduleName = file.fileMeta().moduleName();
        String relativePath = file.fileMeta().relativePath();
        String expectedPathPrefix = "modules/" + moduleName + "/" + expectedSuffix;

        if (!relativePath.startsWith(expectedPathPrefix)) {
            context.addError(
                    clazz.getSimpleName() + " file must be under '" + expectedPathPrefix + "':" +
                            "actual path is '" + relativePath + "'",
                    file.range(),
                    file.fileMeta()
            );
        }
    }
}