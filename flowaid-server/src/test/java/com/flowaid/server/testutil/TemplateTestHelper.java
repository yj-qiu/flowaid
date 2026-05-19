package com.flowaid.server.testutil;

import org.springframework.jdbc.core.JdbcTemplate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * 集成测试辅助工具：在临时 rootPath 下创建模板目录和资源记录。
 * <p>
 * 使用方法：
 * <pre>{@code
 * TemplateTestHelper.setupTemplates(jdbcTemplate, rootPath);
 * }</pre>
 */
public class TemplateTestHelper {

    private static final int TEMPLATES_DIR_ID = 1000;
    private static final int PROVIDED_DIR_ID = 1001;

    /** 模板文件名 → 模板内容（最小化可用内容） */
    private static final Map<String, String> TEMPLATES = new HashMap<>();
    static {
        TEMPLATES.put("entity.ftl", "<#-- entity -->package ${data.packageName};\n\npublic class ${data.className} extends BaseEntity {\n}");
        TEMPLATES.put("controller.ftl", "<#-- controller -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        TEMPLATES.put("service.ftl", "<#-- service -->package ${data.packageName};\n\npublic interface ${data.className} {\n}");
        TEMPLATES.put("serviceImpl.ftl", "<#-- serviceImpl -->package ${data.packageName};\n\npublic class ${data.serviceNameImpl} {\n}");
        TEMPLATES.put("component.ftl", "<#-- component -->package ${data.packageName};\n\n@Component\npublic class ${data.className} {\n}");
        TEMPLATES.put("request.ftl", "<#-- request -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        TEMPLATES.put("response.ftl", "<#-- response -->package ${data.packageName};\n\npublic class ${data.className} {\n}");
        TEMPLATES.put("mapper.ftl", "<#-- mapper -->package ${data.packageName};\n\npublic interface ${data.className} {\n}");
        TEMPLATES.put("mapperXml.ftl", "<mapper namespace=\"${data.namespace}\">\n</mapper>\n");
        TEMPLATES.put("enum.ftl", "<#-- enum -->package ${data.packageName};\n\npublic enum ${data.className} {\n}");
        TEMPLATES.put("util.ftl", "<#-- util -->package ${data.packageName};\n\npublic final class ${data.className} {\n}");
    }

    private static final Map<String, String> PROVIDED_TEMPLATES = new HashMap<>();
    static {
        PROVIDED_TEMPLATES.put("r.ftl", "package ${data.basePackage}.common.entity;\n\npublic class R<T> {\n    private int code;\n    private T data;\n}");
        PROVIDED_TEMPLATES.put("baseEntity.ftl", "package ${data.basePackage}.common.entity;\n\npublic class BaseEntity {\n    private Long id;\n}");
    }

    private TemplateTestHelper() {}

    /**
     * 在 rootPath 下创建 templates/ 目录及 .ftl 文件，同时注册 DB resource 记录。
     * 每个模板使用最小化但语法正确的 FreeMarker 内容。
     */
    public static void setupTemplates(JdbcTemplate jdbc, Path rootPath) throws IOException {
        Path templatesDir = rootPath.resolve("templates");
        Path providedDir = templatesDir.resolve("provided");
        Files.createDirectories(providedDir);

        jdbc.execute("INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (" + TEMPLATES_DIR_ID + ", 1, 'templates', 0)");
        jdbc.execute("INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (" + PROVIDED_DIR_ID + ", " + TEMPLATES_DIR_ID + ", 'templates/provided', 0)");

        int id = 1010;
        for (var entry : TEMPLATES.entrySet()) {
            Path file = templatesDir.resolve(entry.getKey());
            Files.writeString(file, entry.getValue());
            jdbc.execute("INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (" + id + ", " + TEMPLATES_DIR_ID + ", 'templates/" + entry.getKey() + "', 1)");
            id++;
        }

        id = 1030;
        for (var entry : PROVIDED_TEMPLATES.entrySet()) {
            Path file = providedDir.resolve(entry.getKey());
            Files.writeString(file, entry.getValue());
            jdbc.execute("INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (" + id + ", " + PROVIDED_DIR_ID + ", 'templates/provided/" + entry.getKey() + "', 1)");
            id++;
        }
    }
}
