package com.flowaid.server.interfaces.filesystem;

import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.Folder;
import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.filesystem.interfaces.controller.FileSystemController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FileSystemController.class)
class FileSystemControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private FileSystemService fileSystemService;

    @Test
    void createDirectory_shouldReturn201() throws Exception {
        when(fileSystemService.createFolder("/test")).thenReturn(
                new Folder(new Resource(1L, 0L, "/test", ResourceType.DIRECTORY), List.of()));
        mockMvc.perform(post("/files/directories")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"path\": \"/test\"}"))
            .andExpect(status().isCreated());
    }

    @Test
    void deleteFile_shouldReturn204() throws Exception {
        mockMvc.perform(delete("/files/files/test.fld"))
            .andExpect(status().isNoContent());
        verify(fileSystemService).deleteFile("test.fld");
    }

    @Test
    void moveFile_shouldReturn204() throws Exception {
        mockMvc.perform(patch("/files/files/old.fld")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"newPath\": \"new.fld\"}"))
            .andExpect(status().isNoContent());
        verify(fileSystemService).moveFile("old.fld", "new.fld");
    }

    @Test
    void readDirectory_shouldReturn200() throws Exception {
        when(fileSystemService.readFolder("test")).thenReturn(
                new Folder(new Resource(1L, 0L, "test", ResourceType.DIRECTORY), List.of()));
        mockMvc.perform(get("/files/directories/test"))
            .andExpect(status().isOk());
    }
}
