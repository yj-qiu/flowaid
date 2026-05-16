package com.flowaid.server.smoke;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.util.Base64;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_CLASS)
class VersioningSmokeTest {

    @Autowired private TestRestTemplate rest;

    private String dirNoSlash;
    private String fileNoSlash;

    @BeforeEach
    void setup() {
        String ns = UUID.randomUUID().toString().substring(0, 8);
        dirNoSlash = "smoke-v-" + ns;
        fileNoSlash = dirNoSlash + "/test.fld";
        rest.postForEntity("/files/directories", Map.of("path", dirNoSlash), Void.class);
        rest.postForEntity("/files/files", Map.of("path", fileNoSlash), Void.class);
    }

    @Test
    void versionLifecycle_shouldWork() {
        String encoded = Base64.getEncoder().encodeToString("v1".getBytes());
        String bodyJson = "{\"content\":\"" + encoded + "\"}";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(bodyJson, headers);

        String fileUrl = "/versioning/files/content/" + fileNoSlash;
        ResponseEntity<String> write1 = rest.exchange(
                fileUrl, HttpMethod.POST,
                request, String.class);
        assertThat(write1.getStatusCode()).isEqualTo(HttpStatus.OK);

        ResponseEntity<byte[]> read1 = rest.getForEntity(
                fileUrl, byte[].class);
        assertThat(read1.getStatusCode()).isEqualTo(HttpStatus.OK);
        Assertions.assertNotNull(read1.getBody());
        assertThat(new String(read1.getBody())).isEqualTo("v1");
    }
}
