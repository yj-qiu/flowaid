package com.flowaid.core.dsl.parser.util;

import com.flowaid.core.dsl.model.FlowaidFile;
import com.flowaid.core.dsl.parser.DefaultFlowaidParser;
import com.flowaid.core.dsl.parser.DslException;
import com.flowaid.core.dsl.parser.FlowaidParser;
import org.antlr.v4.runtime.RecognitionException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class TestDslHelper {

    private static final FlowaidParser PARSER = new DefaultFlowaidParser();

    public static FlowaidFile parse(String dsl) {
        return PARSER.parse(dsl);
    }

    public static FlowaidFile parseFile(String resourcePath) {
        try (InputStream is = TestDslHelper.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new RuntimeException("Resource not found: " + resourcePath);
            }
            String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            return PARSER.parse(content);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read resource: " + resourcePath, e);
        }
    }

    public static void assertSuccess(String dsl, String testName) {
        try {
            PARSER.parse(dsl);
            System.out.println("[PASS] " + testName);
        } catch (Exception e) {
            System.out.println("[FAIL] " + testName);
            System.out.println("  Error: " + e.getMessage());
            throw e;
        }
    }

    public static void assertFail(String dsl, String testName) {
        try {
            PARSER.parse(dsl);
            System.out.println("[FAIL] " + testName + " - Expected parse to fail but it succeeded");
            throw new AssertionError("Expected parse to fail but it succeeded");
        } catch (DslException | RecognitionException e) {
            System.out.println("[PASS] " + testName + " - Correctly failed with: " + e.getClass().getSimpleName());
        } catch (Exception e) {
            System.out.println("[PASS] " + testName + " - Correctly failed");
        }
    }

    public static void assertSuccessFile(String resourcePath, String testName) {
        try {
            parseFile(resourcePath);
            System.out.println("[PASS] " + testName);
        } catch (Exception e) {
            System.out.println("[FAIL] " + testName + " - " + resourcePath);
            System.out.println("  Error: " + e.getMessage());
            throw e;
        }
    }

    public static void assertFailFile(String resourcePath, String testName) {
        try {
            parseFile(resourcePath);
            System.out.println("[FAIL] " + testName + " - Expected parse to fail but it succeeded");
            throw new AssertionError("Expected parse to fail but it succeeded");
        } catch (Exception e) {
            System.out.println("[PASS] " + testName + " - Correctly failed");
        }
    }
}