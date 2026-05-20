package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.definition.ModuleFile;

import java.util.*;

/**
 * 未声明文件校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>检查所有 FileMeta 与 module 中 declared 文件之间的差距</li>
 *   <li>确定哪些文件存在但未在 module 中声明</li>
 * </ul>
 *
 * <h2>错误级别</h2>
 * <ul>
 *   <li>Warning - 文件存在但未在 module 中声明</li>
 * </ul>
 */
public class UndeclaredFileValidator implements Validator {

    @Override
    public String name() {
        return "UndeclaredFileValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.ModuleVisited m) {
            validate(m.module(), context);
        }
    }

    private void validate(ModuleFile module, ValidatingContext context) {
        String moduleName = module.identifier();
        Set<String> declaredFiles = collectDeclaredFiles(module);
        List<FileMeta> allFiles = context.moduleContext().getAllFiles();

        for (FileMeta fileMeta : allFiles) {
            if (!moduleName.equals(fileMeta.moduleName()) || fileMeta.fileName().endsWith(".module")) {
                continue;
            }

            String fileNameWithoutExt = fileMeta.fileName();
            if (!declaredFiles.contains(fileNameWithoutExt)) {
                context.addWarning(
                        "File '" + fileNameWithoutExt + "' exists in module directory but is not declared in " + moduleName + ".module",
                        module.range(),
                        module.fileMeta()
                );
            }
        }
    }

    private Set<String> collectDeclaredFiles(ModuleFile module) {
        Set<String> declared = new HashSet<>();
        module.services().forEach(ref -> declared.add(ref.rawText()));
        module.controllers().forEach(ref -> declared.add(ref.rawText()));
        module.entities().forEach(ref -> declared.add(ref.rawText()));
        module.utils().forEach(ref -> declared.add(ref.rawText()));
        module.components().forEach(ref -> declared.add(ref.rawText()));
        return declared;
    }
}