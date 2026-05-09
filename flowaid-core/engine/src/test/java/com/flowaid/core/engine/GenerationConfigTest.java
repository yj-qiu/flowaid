package com.flowaid.core.engine;

import org.junit.Test;

import static org.junit.Assert.*;

public class GenerationConfigTest {

    @Test
    public void testCreation() {
        GenerationConfig config = new GenerationConfig("com.example");
        assertEquals("com.example", config.basePackage());
    }

    @Test
    public void testEquality() {
        GenerationConfig config1 = new GenerationConfig("com.example");
        GenerationConfig config2 = new GenerationConfig("com.example");
        GenerationConfig config3 = new GenerationConfig("com.other");

        assertEquals(config1, config2);
        assertNotEquals(config1, config3);
    }
}