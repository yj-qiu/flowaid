package com.flowaid.server.infrastructure.compiler;

import com.flowaid.server.compiler.application.service.CompilationAppService;
import com.flowaid.server.testutil.TemplateTestHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
class CoreDslCompilerIntegrationTest {

    private static final String TEST_ID = UUID.randomUUID().toString();
    private static final String ROOT_PATH = "target/flowaid-test-fs-" + TEST_ID;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("flowaid.filesystem.root-path", () -> ROOT_PATH);
        registry.add("spring.datasource.url", () -> "jdbc:sqlite:target/flowaid-test-db-" + TEST_ID);
    }

    @Autowired private CompilationAppService appService;
    @Autowired private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void setup() throws Exception {
        jdbcTemplate.execute("DELETE FROM resource WHERE path LIKE 'modules%'");
        Path modulesPath = Paths.get(ROOT_PATH, "modules");
        if (Files.exists(modulesPath)) {
            try (var walk = Files.walk(modulesPath)) {
                walk.sorted(Comparator.reverseOrder()).forEach(p -> { try { Files.deleteIfExists(p); } catch (Exception ignored) {} });
            }
        }
        Files.createDirectories(modulesPath);
        jdbcTemplate.execute("INSERT INTO resource (id, parent_id, path, type) VALUES (200, 1, 'modules', 0)");

        // 初始化模板目录和资源
        TemplateTestHelper.setupTemplates(jdbcTemplate, Paths.get(ROOT_PATH));

        Path testModPath = Paths.get(ROOT_PATH, "modules", "testmod");
        Files.createDirectories(testModPath);
        jdbcTemplate.execute("INSERT INTO resource (id, parent_id, path, type) VALUES (201, 200, 'modules/testmod', 0)");

        Path fldFile = Paths.get(ROOT_PATH, "modules", "testmod", "EmptyEnum.fld");
        Files.writeString(fldFile, "enum EmptyEnum []");
        jdbcTemplate.execute("INSERT INTO resource (id, parent_id, path, type) VALUES (202, 201, 'modules/testmod/EmptyEnum.fld', 1)");
    }

    @Test
    void compile_withEmptyModules_shouldNotThrow() {
        var result = appService.compile();
        assertThat(result).isNotNull();
    }

    @Test
    void compileAndGenerate_withEmptyModules_shouldNotThrow() {
        var compileResult = appService.compile();
        assertThat(compileResult).isNotNull();
        assertThat(compileResult.isSuccess()).isTrue();
        var generateResult = appService.generate();
        assertThat(generateResult).isNotNull();
    }
}