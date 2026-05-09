package com.flowaid.core.engine;

import org.junit.Test;

import static org.junit.Assert.*;

public class GenerationExceptionTest {

    @Test
    public void testMessageConstructor() {
        GenerationException ex = new GenerationException("test message");
        assertEquals("test message", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    public void testMessageAndCauseConstructor() {
        Throwable cause = new RuntimeException("cause");
        GenerationException ex = new GenerationException("test message", cause);
        assertEquals("test message", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    public void testInheritance() {
        GenerationException ex = new GenerationException("test");
        assertTrue(ex instanceof RuntimeException);
    }
}