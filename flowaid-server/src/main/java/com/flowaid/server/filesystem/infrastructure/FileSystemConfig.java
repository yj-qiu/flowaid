package com.flowaid.server.filesystem.infrastructure;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "flowaid.filesystem")
public class FileSystemConfig {
    private String rootPath;
}
