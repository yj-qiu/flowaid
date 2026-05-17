package com.flowaid.server.smoke;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
class FileSystemSmokeTest {

    @Autowired private TestRestTemplate rest;

    private String dirNoSlash;
    private String fileNoSlash;

    @BeforeEach
    void setup() {
        String ns = UUID.randomUUID().toString();
        dirNoSlash = "smoke-" + ns;
        fileNoSlash = dirNoSlash + "/hello.fld";
    }

    @Test
    void fileLifecycle_shouldWork() {
        ResponseEntity<Void> createDir = rest.postForEntity(
                "/files/directories", Map.of("path", dirNoSlash), Void.class);
        assertThat(createDir.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        ResponseEntity<Void> createFile = rest.postForEntity(
                "/files/files", Map.of("path", fileNoSlash), Void.class);
        assertThat(createFile.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        var readDir = rest.getForEntity(
                "/files/directories/{path}", String.class, dirNoSlash);
        assertThat(readDir.getStatusCode()).isEqualTo(HttpStatus.OK);

        var deleteFile = rest.exchange(
                "/files/files/" + fileNoSlash, HttpMethod.DELETE, null,
                Void.class);
        assertThat(deleteFile.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        var deleteDir = rest.exchange(
                "/files/directories/" + dirNoSlash, HttpMethod.DELETE, null,
                Void.class);
        assertThat(deleteDir.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }
}
