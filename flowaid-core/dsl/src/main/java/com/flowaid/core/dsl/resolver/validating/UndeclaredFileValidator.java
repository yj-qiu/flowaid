package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.ModuleFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

/**
 * 未声明文件校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>扫描模块目录下的所有 .fld 文件</li>
 *   <li>检查是否在对应的 .module 文件中声明</li>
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
        if (event instanceof ValidatingEvent.ModuleVisited e) {
            validate(e.module(), context);
        }
    }

    private void validate(ModuleFile module, ValidatingContext context) {
        Path moduleDir = module.filePath().getParent();
        if (moduleDir == null) {
            return;
        }

        Set<String> declaredFiles = collectDeclaredFiles(module);
        Set<String> actualFiles = scanActualFiles(moduleDir);

        for (String fileName : actualFiles) {
            if (!declaredFiles.contains(fileName)) {
                context.addWarning(
                        "File '" + fileName + "' exists in module directory but is not declared in " + module.identifier() + ".module",
                        module.range(),
                        context.getFilename(module.filePath())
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

    private Set<String> scanActualFiles(Path moduleDir) {
        Set<String> files = new HashSet<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(moduleDir, "*.fld")) {
            for (Path entry : stream) {
                String fileName = entry.getFileName().toString();
                files.add(fileName.substring(0, fileName.lastIndexOf('.')));
            }
        } catch (IOException | DirectoryIteratorException e) {
            // ignore
        }
        return files;
    }
}