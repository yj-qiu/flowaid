package com.flowaid.server.compiler.domain.service;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.server.compiler.domain.model.Compilation;

import java.util.List;
import java.util.Map;

public interface CompilerService {

    Compilation compile(List<FileMeta> files, Map<FileMeta, String> fileContents);

    Compilation compile();

    Compilation plan(Compilation compilation);

    Compilation generate(Compilation compilation);

    Compilation generate(Compilation compilation, String fileId);
}
