package com.flowaid.server.filesystem.infrastructure.config;

import com.flowaid.server.filesystem.domain.repository.FileRepository;
import com.flowaid.server.filesystem.domain.repository.FolderRepository;
import com.flowaid.server.filesystem.infrastructure.mapper.ResourceMapper;
import com.flowaid.server.filesystem.infrastructure.repository.LocalFileSystemFileRepository;
import com.flowaid.server.filesystem.infrastructure.repository.LocalFileSystemFolderRepository;
import com.flowaid.server.filesystem.infrastructure.util.ResourceLockManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class FileSystemConfiguration {

    @Value("flowaid.filesystem.root-path")
    private String rootPath;

    @Bean
    public Path rootPath() {
        return Paths.get(rootPath);
    }
}
