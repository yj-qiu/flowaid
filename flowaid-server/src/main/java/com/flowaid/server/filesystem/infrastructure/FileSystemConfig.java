package com.flowaid.server.filesystem.infrastructure;

import lombok.Data;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@ConfigurationProperties(prefix = "flowaid.filesystem")
public class FileSystemConfig {
    private String rootPath;
}
