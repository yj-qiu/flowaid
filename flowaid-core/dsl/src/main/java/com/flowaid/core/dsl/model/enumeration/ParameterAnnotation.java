package com.flowaid.core.dsl.model.enumeration;

public enum ParameterAnnotation {
    PATH_VARIABLE("@PathVariable"),
    REQUEST_PARAM("@RequestParam"),
    REQUEST_BODY("@RequestBody"),
    REQUEST_HEADER("@RequestHeader");

    private final String annotation;

    ParameterAnnotation(String annotation) {
        this.annotation = annotation;
    }

    public String annotation() {
        return annotation;
    }

    public static ParameterAnnotation fromString(String text) {
        for (ParameterAnnotation pa : values()) {
            if (pa.name().equalsIgnoreCase(text) || pa.annotation.equalsIgnoreCase(text)) {
                return pa;
            }
        }
        throw new IllegalArgumentException("Unknown parameter annotation: " + text);
    }
}