package com.flowaid.server.domain.versioning;

import com.flowaid.server.versioning.domain.model.FileHead;
import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.VersionConflictException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FileHeadTest {

    @Test
    void createVersion_shouldSucceed_whenFirstVersion() {
        FileHead head = new FileHead(new FilePath("/test.fld"));
        var version = head.createVersion("hello".getBytes(), null);

        assertThat(version.versionNumber()).isEqualTo(1);
        assertThat(head.versionNumber()).isEqualTo(1);
    }

    @Test
    void createVersion_shouldSucceed_whenBaseVersionMatchesHead() {
        FileHead head = new FileHead(new FilePath("/test.fld"));
        String headId = head.headVersionId().value();
        head.createVersion("v1".getBytes(), null);

        var version = head.createVersion("v2".getBytes(), headId);
        assertThat(version.versionNumber()).isEqualTo(2);
        assertThat(head.versionNumber()).isEqualTo(2);
    }

    @Test
    void createVersion_shouldThrowConflictException_whenBaseVersionMismatch() {
        FileHead head = new FileHead(new FilePath("/test.fld"));
        head.createVersion("v1".getBytes(), null);

        assertThatThrownBy(() -> head.createVersion("v2".getBytes(), "stale-id"))
                .isInstanceOf(VersionConflictException.class);
    }
}
