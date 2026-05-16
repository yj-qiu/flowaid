package com.flowaid.server.interfaces.versioning;

import com.flowaid.server.versioning.application.service.VersioningAppService;
import com.flowaid.server.versioning.domain.model.VersionConflictException;
import com.flowaid.server.versioning.interfaces.controller.VersioningController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Base64;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VersioningController.class)
class VersioningControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private VersioningAppService appService;

    @Test
    void writeContent_shouldReturn200() throws Exception {
        String json = """
                {"content": "%s", "baseVersionId": "v1"}
                """.formatted(Base64.getEncoder().encodeToString("hello".getBytes()));

        mockMvc.perform(post("/versioning/files/content/test.fld")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isOk());
    }

    @Test
    void writeContent_withConflict_shouldReturn409() throws Exception {
        String json = """
                {"content": "aGVsbG8=", "baseVersionId": "stale"}
                """;
        doThrow(new VersionConflictException("test.fld", "stale", "current"))
                .when(appService).writeContent(eq("test.fld"), any(), eq("stale"));

        mockMvc.perform(post("/versioning/files/content/test.fld")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isConflict());
    }

    @Test
    void readContent_shouldReturn200WithContent() throws Exception {
        when(appService.readContent("test.fld")).thenReturn("hello".getBytes());
        when(appService.getCurrentHeadVersionId("test.fld")).thenReturn("head-1");

        mockMvc.perform(get("/versioning/files/content/test.fld"))
            .andExpect(status().isOk())
            .andExpect(header().string("X-Version-Id", "head-1"));
    }

    @Test
    void listVersions_shouldReturn200() throws Exception {
        mockMvc.perform(get("/versioning/files/versions/test.fld?page=1&size=20"))
            .andExpect(status().isOk());
    }
}
