package com.flowaid.server.interfaces.compiler;

import com.flowaid.server.compiler.application.service.CompilationAppService;
import com.flowaid.server.compiler.interfaces.controller.CompilerController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CompilerController.class)
class CompilerControllerTest {

    @Autowired private MockMvc mockMvc;
    @MockitoBean private CompilationAppService appService;

    @Test
    void compile_shouldReturn200() throws Exception {
        mockMvc.perform(post("/compiler/compile"))
            .andExpect(status().isOk());
    }

    @Test
    void generate_shouldReturn200() throws Exception {
        mockMvc.perform(post("/compiler/generate"))
            .andExpect(status().isOk());
    }

    @Test
    void compileAndGenerate_shouldReturn200() throws Exception {
        mockMvc.perform(post("/compiler/compile-and-generate"))
            .andExpect(status().isOk());
    }
}
