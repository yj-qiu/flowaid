package com.flowaid.server.compiler.infrastructure;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "flowaid.compiler")
public class CompilerConfig {
    private String basePackage = "com.example";
    private String templatePath = "templates";
}