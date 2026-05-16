package com.flowaid.server.application.filesystem;

import com.flowaid.server.filesystem.application.service.FileSystemService;
import com.flowaid.server.filesystem.domain.model.Folder;
import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.vo.ResourceRef;
import com.flowaid.server.filesystem.domain.model.vo.ResourceType;
import com.flowaid.server.filesystem.domain.repository.FileRepository;
import com.flowaid.server.filesystem.domain.repository.FolderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FileSystemServiceTest {

    @Mock private FileRepository fileRepository;
    @Mock private FolderRepository folderRepository;
    @InjectMocks private FileSystemService fileSystemService;

    @Test
    void createFolder_shouldCallRepository() {
        when(folderRepository.create("/test")).thenReturn(
                new Folder(new Resource(0L, 0L, "/test", ResourceType.DIRECTORY), List.of()));
        var result = fileSystemService.createFolder("/test");
        assertThat(result.getPath()).isEqualTo("/test");
        verify(folderRepository).create("/test");
    }

    @Test
    void createFile_shouldCallRepository() {
        Resource resource = new Resource(1L, 0L, "/test/f.fld", ResourceType.FILE);
        when(fileRepository.create("/test/f.fld")).thenReturn(
                new com.flowaid.server.filesystem.domain.model.File(resource, null));
        var result = fileSystemService.createFile("/test/f.fld");
        assertThat(result.getPath()).isEqualTo("/test/f.fld");
        verify(fileRepository).create("/test/f.fld");
    }

    @Test
    void deleteFile_shouldCallRepository() {
        fileSystemService.deleteFile("/test/f.fld");
        verify(fileRepository).delete("/test/f.fld");
    }

    @Test
    void readFolder_shouldReturnFolder() {
        Folder folder = new Folder(new Resource(1L, 0L, "/test", ResourceType.DIRECTORY), List.of());
        when(folderRepository.read("/test")).thenReturn(folder);
        var result = fileSystemService.readFolder("/test");
        assertThat(result.getPath()).isEqualTo("/test");
        verify(folderRepository).read("/test");
    }

    @Test
    void moveFile_shouldCallRepository() {
        fileSystemService.moveFile("/test/a.fld", "/test/b.fld");
        verify(fileRepository).move("/test/a.fld", "/test/b.fld");
    }
}
