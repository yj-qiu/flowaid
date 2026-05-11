package com.flowaid.server.filesystem.infrastructure;

import com.flowaid.server.filesystem.domain.repository.ResourceRepository;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(FileSystemConfig.class)
public class FileSystemConfiguration {

    @Bean
    public ResourceRepository resourceRepository(FileSystemConfig config) {
        String rootPath = config.getRootPath();
        if (rootPath == null || rootPath.isBlank()) {
            throw new IllegalStateException("flowaid.filesystem.root-path must be configured");
        }
        return new LocalFileSystemRepository(rootPath);
    }
}
