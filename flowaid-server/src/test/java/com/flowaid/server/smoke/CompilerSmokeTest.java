package com.flowaid.server.smoke;

import com.flowaid.server.testutil.TemplateTestHelper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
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

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
class CompilerSmokeTest {

    private static final String TEST_ID = UUID.randomUUID().toString();
    private static final String ROOT_PATH = "target/flowaid-test-fs-" + TEST_ID;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("flowaid.filesystem.root-path", () -> ROOT_PATH);
        registry.add("spring.datasource.url", () -> "jdbc:sqlite:target/flowaid-test-db-" + TEST_ID);
    }

    @Autowired private TestRestTemplate rest;
    @Autowired private JdbcTemplate jdbcTemplate;

    @Test
    void compile_shouldReturn200() throws Exception {
        // 初始化模板目录和资源
        TemplateTestHelper.setupTemplates(jdbcTemplate, Paths.get(ROOT_PATH));

        jdbcTemplate.execute("DELETE FROM resource WHERE path LIKE 'modules%'");
        Path modulesPath = Paths.get(ROOT_PATH, "modules");
        if (Files.exists(modulesPath)) {
            try (var walk = Files.walk(modulesPath)) {
                walk.sorted(Comparator.reverseOrder()).forEach(p -> { try { Files.deleteIfExists(p); } catch (Exception ignored) {} });
            }
        }
        Files.createDirectories(modulesPath);
        jdbcTemplate.execute("INSERT INTO resource (id, parent_id, path, type) VALUES (300, 1, 'modules', 0)");
        var response = rest.postForEntity("/compiler/compile", null, String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}