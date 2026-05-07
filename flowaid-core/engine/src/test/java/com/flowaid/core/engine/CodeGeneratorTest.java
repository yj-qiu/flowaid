package com.flowaid.core.engine;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.resolver.DslProcessor;
import com.flowaid.core.dsl.resolver.FlowaidDslProcessor;
import com.flowaid.core.engine.generator.CodeGenerator;
import org.junit.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.*;

public class CodeGeneratorTest {

    @Test
    public void shouldGenerateServiceImpl() throws IOException {
        Path modulePath = Path.of("src/test/.flowaid");
        Path outputDir = Path.of("target/generated-sources");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        CodeGenerator generator = new CodeGenerator(context, "com.example");
        String code = generator.generateServiceImpl("order", "OrderService");

        Path outputPath = outputDir.resolve("OrderServiceImpl.java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, code);

        System.out.println("=== Generated OrderServiceImpl.java ===");
        System.out.println(code);

        assertNotNull(code);
        assertTrue(code.contains("package com.example.order.service"));
        assertTrue(code.contains("public class OrderServiceImpl implements OrderService"));
        assertTrue(code.contains("@Service"));
        assertTrue(code.contains("public Order create("));
    }

    @Test
    public void shouldGenerateController() throws IOException {
        Path modulePath = Path.of("src/test/.flowaid");
        Path outputDir = Path.of("target/generated-sources");

        DslProcessor processor = new FlowaidDslProcessor();
        ModuleContext context = processor.process(modulePath);

        CodeGenerator generator = new CodeGenerator(context, "com.example");
        String code = generator.generateController("order", "OrderController");

        Path outputPath = outputDir.resolve("OrderController.java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, code);

        System.out.println("=== Generated OrderController.java ===");
        System.out.println(code);

        assertNotNull(code);
        assertTrue(code.contains("package com.example.order.controller"));
        assertTrue(code.contains("@RestController"));
        assertTrue(code.contains("@RequestMapping"));
        assertTrue(code.contains("public class OrderController"));
        assertTrue(code.contains("@Autowired"));
    }
}