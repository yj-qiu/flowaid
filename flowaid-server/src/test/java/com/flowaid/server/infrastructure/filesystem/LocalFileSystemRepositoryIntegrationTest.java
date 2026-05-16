package com.flowaid.server.infrastructure.filesystem;

import com.flowaid.server.filesystem.application.service.FileSystemService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class LocalFileSystemRepositoryIntegrationTest {

    @Autowired private FileSystemService fileSystemService;

    private static String ns(String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    void createDirectory_thenRead_shouldListChildren() {
        var dir = ns("ls");
        fileSystemService.createFolder(dir);
        fileSystemService.createFile(dir + "/a.fld");
        var children = fileSystemService.list(dir).toList();
        assertThat(children).hasSize(1);
    }

    @Test
    void createFile_thenDelete_shouldRemove() {
        var dir = ns("ls2");
        fileSystemService.createFolder(dir);
        fileSystemService.createFile(dir + "/f.fld");
        fileSystemService.deleteFile(dir + "/f.fld");
        var children = fileSystemService.list(dir).toList();
        assertThat(children).isEmpty();
    }

    @Test
    void moveFile_shouldUpdatePaths() {
        var src = ns("src");
        var dst = ns("dst");
        fileSystemService.createFolder(src);
        fileSystemService.createFolder(dst);
        fileSystemService.createFile(src + "/m.fld");
        fileSystemService.moveFile(src + "/m.fld", dst + "/m.fld");

        var srcChildren = fileSystemService.list(src).toList();
        assertThat(srcChildren).isEmpty();
        var dstChildren = fileSystemService.list(dst).toList();
        assertThat(dstChildren).hasSize(1);
    }

    @Test
    void createNestedDirectories_shouldWork() {
        var base = ns("nested");
        fileSystemService.createFolder(base);
        fileSystemService.createFolder(base + "/a");
        fileSystemService.createFolder(base + "/a/b");
        var folder = fileSystemService.createFolder(base + "/a/b/c");
        assertThat(folder.getPath()).isEqualTo(base + "/a/b/c");
    }
}
