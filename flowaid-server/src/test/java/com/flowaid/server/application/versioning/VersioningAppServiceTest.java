package com.flowaid.server.application.versioning;

import com.flowaid.server.versioning.application.service.VersioningAppService;
import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;
import com.flowaid.server.versioning.domain.model.VersionId;
import com.flowaid.server.versioning.domain.service.VersionGuardService;
import com.flowaid.server.versioning.interfaces.dto.VersionChainDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VersioningAppServiceTest {

    @Mock private VersionGuardService versionGuardService;
    @InjectMocks private VersioningAppService appService;

    @Test
    void writeContent_shouldDelegateToGuardService() {
        appService.writeContent("/test.fld", "hello".getBytes(), "base-1");
        verify(versionGuardService).write(new FilePath("/test.fld"), "hello".getBytes(), "base-1");
    }

    @Test
    void readContent_shouldDelegateToGuardService() {
        when(versionGuardService.read(new FilePath("/test.fld"))).thenReturn("hello".getBytes());
        byte[] result = appService.readContent("/test.fld");
        assertThat(result).isEqualTo("hello".getBytes());
        verify(versionGuardService).read(new FilePath("/test.fld"));
    }

    @Test
    void getVersionHistory_shouldMapDomainToDto() {
        FilePath path = new FilePath("/test.fld");
        FileVersion v1 = FileVersion.createNew(path, VersionId.generate(), 1, "v1".getBytes());
        FileVersion v2 = FileVersion.createNew(path, VersionId.generate(), 2, "v2".getBytes());

        when(versionGuardService.listVersions(eq(path), eq(1), eq(20))).thenReturn(List.of(v2, v1));
        when(versionGuardService.countVersions(eq(path))).thenReturn(2L);

        VersionChainDto result = appService.getVersionHistory("/test.fld", 1, 20);
        assertThat(result.getTotal()).isEqualTo(2);
        assertThat(result.getVersions()).hasSize(2);
    }

    @Test
    void getCurrentHeadVersionId_shouldDelegateToGuardService() {
        when(versionGuardService.getCurrentHeadVersionId(new FilePath("/test.fld"))).thenReturn("head-1");
        String result = appService.getCurrentHeadVersionId("/test.fld");
        assertThat(result).isEqualTo("head-1");
        verify(versionGuardService).getCurrentHeadVersionId(new FilePath("/test.fld"));
    }
}
