package com.flowaid.server.application.compiler;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.server.compiler.application.service.CompilationAppService;
import com.flowaid.server.compiler.domain.model.Compilation;
import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.versioning.application.service.VersioningAppService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompilationAppServiceTest {

    @Mock private FileSystemService fileSystemService;
    @Mock private VersioningAppService versioningAppService;
    @Mock private CompilerService compilerService;
    @InjectMocks private CompilationAppService appService;

    @BeforeEach
    void setup() {
        when(fileSystemService.list("modules")).thenAnswer(invocation -> Stream.empty());
    }

    private Compilation successfulCompilation() {
        Compilation compilation = new Compilation();
        compilation.markCompiled(mock(ModuleContext.class),
                new CompileResult(true, List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), List.of()));
        return compilation;
    }

    @Test
    void compile_shouldCallCompilerService() {
        Compilation compilation = successfulCompilation();
        when(compilerService.compile(anyList(), anyMap())).thenReturn(compilation);

        var result = appService.compile();
        assertThat(result.isSuccess()).isTrue();
        verify(compilerService).compile(anyList(), anyMap());
    }

    @Test
    void generate_shouldCallCompilerService() {
        Compilation compilation = successfulCompilation();
        when(compilerService.compile(anyList(), anyMap())).thenReturn(compilation);
        when(compilerService.generate(any(Compilation.class))).thenAnswer(invocation -> {
            Compilation c = invocation.getArgument(0);
            c.markGenerated(GenerateResult.succeeded(List.of()));
            return c;
        });

        var result = appService.generate();
        assertThat(result.isSuccess()).isTrue();
        verify(compilerService).generate(any(Compilation.class));
    }

    @Test
    void compileAndGenerate_shouldChainCalls() {
        Compilation compilation = successfulCompilation();
        when(compilerService.compile(anyList(), anyMap())).thenReturn(compilation);
        when(compilerService.generate(any(Compilation.class))).thenAnswer(invocation -> {
            Compilation c = invocation.getArgument(0);
            c.markGenerated(GenerateResult.succeeded(List.of()));
            return c;
        });

        var result = appService.compileAndGenerate();
        assertThat(result.isSuccess()).isTrue();
        verify(compilerService, times(2)).compile(anyList(), anyMap());
        verify(compilerService).generate(any(Compilation.class));
    }

    @Test
    void compileAndGenerate_whenCompileFails_shouldNotGenerate() {
        Compilation compilation = new Compilation();
        compilation.markCompiled(mock(ModuleContext.class),
                new CompileResult(false, List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), List.of()));
        when(compilerService.compile(anyList(), anyMap())).thenReturn(compilation);

        var result = appService.compileAndGenerate();
        assertThat(result.isSuccess()).isFalse();
        verify(compilerService).compile(anyList(), anyMap());
        verify(compilerService, never()).generate(any());
    }
}
