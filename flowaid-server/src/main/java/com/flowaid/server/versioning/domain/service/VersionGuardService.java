package com.flowaid.server.versioning.domain.service;

import com.flowaid.server.versioning.domain.model.FilePath;
import com.flowaid.server.versioning.domain.model.FileVersion;

import java.util.List;

public interface VersionGuardService {

    byte[] read(FilePath path);

    void write(FilePath path, byte[] newContent, String baseVersionId);

    List<FileVersion> listVersions(FilePath path, int page, int size);

    long countVersions(FilePath path);

    String getCurrentHeadVersionId(FilePath path);
}
