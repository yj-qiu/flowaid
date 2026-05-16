package com.flowaid.server.infrastructure.versioning;

import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.VersionConflictException;
import com.flowaid.server.versioning.infrastructure.service.CoreVersionGuardService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class CoreVersionGuardServiceIntegrationTest {

    @Autowired private CoreVersionGuardService guardService;
    @Autowired private FileSystemService fileSystemService;

    private String basePath;
    private String testFilePath;
    private FilePath filePath;

    @BeforeEach
    void setup() {
        String ns = UUID.randomUUID().toString().substring(0, 8);
        basePath = "/test-" + ns;
        testFilePath = basePath + "/hello.fld";
        filePath = new FilePath(testFilePath);
        fileSystemService.createFolder(basePath);
        fileSystemService.createFile(testFilePath);
    }

    @Test
    void writeThenRead_shouldReturnSameContent() {
        guardService.write(filePath, "hello".getBytes(), null);
        var result = guardService.read(filePath);
        assertThat(result).isEqualTo("hello".getBytes());
    }

    @Test
    void readContent_shouldMatchLatestWrite() {
        guardService.write(filePath, "v1".getBytes(), null);
        String headId = guardService.getCurrentHeadVersionId(filePath);
        guardService.write(filePath, "v2".getBytes(), headId);
        var result = guardService.read(filePath);
        assertThat(new String(result)).isEqualTo("v2");
    }

    @Test
    void writeTwice_shouldCreateVersionChain() {
        guardService.write(filePath, "v1".getBytes(), null);
        String headId = guardService.getCurrentHeadVersionId(filePath);
        guardService.write(filePath, "v2".getBytes(), headId);
        var chain = guardService.listVersions(filePath, 1, 20);
        assertThat(chain).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void writeWithStaleBaseVersion_shouldThrowConflict() {
        guardService.write(filePath, "v1".getBytes(), null);
        String headId = guardService.getCurrentHeadVersionId(filePath);
        guardService.write(filePath, "v2".getBytes(), headId);
        assertThatThrownBy(() ->
            guardService.write(filePath, "conflict".getBytes(), headId))
            .isInstanceOf(VersionConflictException.class);
    }

    @Test
    void listVersions_shouldReturnPagedResults() {
        guardService.write(filePath, "v1".getBytes(), null);
        for (int i = 2; i <= 5; i++) {
            String headId = guardService.getCurrentHeadVersionId(filePath);
            guardService.write(filePath, ("v" + i).getBytes(), headId);
        }
        var page1 = guardService.listVersions(filePath, 1, 2);
        assertThat(page1).hasSize(2);
        var page2 = guardService.listVersions(filePath, 2, 2);
        assertThat(page2).hasSize(2);
    }
}
