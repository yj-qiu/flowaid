package com.flowaid.server.versioning.interfaces.dto;

import jakarta.validation.constraints.NotBlank;

public class WriteContentRequest {

    @NotBlank
    private String content;

    @NotBlank
    private String baseVersionId;

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getBaseVersionId() { return baseVersionId; }
    public void setBaseVersionId(String baseVersionId) { this.baseVersionId = baseVersionId; }
}
