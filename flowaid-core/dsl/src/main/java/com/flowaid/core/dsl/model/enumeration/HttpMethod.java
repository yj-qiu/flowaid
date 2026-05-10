package com.flowaid.core.dsl.model.enumeration;

public enum HttpMethod {
    GET("Get"),
    POST("Post"),
    PUT("Put"),
    DELETE("Delete"),
    PATCH("Patch");

    private final String titleCase;

    HttpMethod(String titleCase) {
        this.titleCase = titleCase;
    }

    public String titleCase() {
        return titleCase;
    }

    public static HttpMethod fromString(String text) {
        for (HttpMethod method : values()) {
            if (method.name().equalsIgnoreCase(text)) {
                return method;
            }
        }
        throw new IllegalArgumentException("Unknown HTTP method: " + text);
    }
}