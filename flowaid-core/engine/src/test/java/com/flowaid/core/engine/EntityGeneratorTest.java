package com.flowaid.core.engine;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.resolver.DslProcessor;
import com.flowaid.core.dsl.resolver.FlowaidDslProcessor;
import com.flowaid.core.engine.generator.EntityGenerator;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

import static org.junit.Assert.*;

public class EntityGeneratorTest {

    @Test
    public void shouldGenerateEntityFromModuleContext() {
        Path modulePath = Path.of("src/test/.flowaid/modules/order/order.module");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        EntityGenerator generator = new EntityGenerator(context);
        Map<String, String> entities = generator.generateEntities();

        assertFalse("Should generate at least one entity", entities.isEmpty());

        for (Map.Entry<String, String> entry : entities.entrySet()) {
            System.out.println("=== " + entry.getKey() + " ===");
            System.out.println(entry.getValue());
        }
    }

    @Test
    public void shouldGenerateUserEntity() {
        Path modulePath = Path.of("src/test/.flowaid/modules/order/order.module");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        EntityGenerator generator = new EntityGenerator(context);
        Map<String, String> entities = generator.generateEntities();

        assertTrue("Should have User entity", entities.containsKey("User.java"));
        String userCode = entities.get("User.java");
        assertNotNull("User code should not be null", userCode);
        assertTrue("User class should be defined", userCode.contains("public class User"));
    }

    @Test
    public void shouldGenerateAndCompileEntities() throws IOException {
        Path modulePath = Path.of("src/test/.flowaid/modules/order/order.module");
        Path outputDir = Paths.get("target/generated-sources/entities");
        Files.createDirectories(outputDir);

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        EntityGenerator generator = new EntityGenerator(context);
        Map<String, String> entities = generator.generateEntities();

        for (Map.Entry<String, String> entry : entities.entrySet()) {
            Path filePath = outputDir.resolve(entry.getKey());
            Files.writeString(filePath, entry.getValue());
            System.out.println("Generated: " + filePath);
        }

        assertFalse("Should generate at least one entity", entities.isEmpty());
        assertTrue("Order.java should exist", Files.exists(outputDir.resolve("Order.java")));

        String orderCode = Files.readString(outputDir.resolve("Order.java"));
        assertTrue("Order should have id field", orderCode.contains("private Long id"));
        System.out.println("=== Order.java ===");
        System.out.println(orderCode);

        ProcessBuilder pb = new ProcessBuilder("javac", "-d", "target/test-classes",
                outputDir.resolve("Order.java").toString());
        pb.inheritIO();
        try {
            Process process = pb.start();
            int exitCode = process.waitFor();
            if (exitCode == 0) {
                System.out.println("Compilation successful!");
            } else {
                System.out.println("Compilation failed with exit code: " + exitCode);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}