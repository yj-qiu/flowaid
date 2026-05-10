package com.flowaid.core.dsl;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(JUnit4.class)
public class TestGrammar {

    @Test
    public void testAllGrammarFiles() throws Exception {
        List<String> errors = new ArrayList<>();
        Path testModulesPath = Paths.get("src/test/.flowaid/modules");

        if (!Files.exists(testModulesPath)) {
            return;
        }

        Files.walkFileTree(testModulesPath, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                if (file.toString().endsWith(".intention")) {
                    return FileVisitResult.CONTINUE;
                }

                File file1 = file.toFile();
                if (!file1.getName().endsWith(".fld") && !file1.getName().endsWith(".module")) {
                    return FileVisitResult.CONTINUE;
                }

                try {
                    testGrammarFile(file1.getAbsolutePath());
                } catch (Exception e) {
                    errors.add(file.toString() + ": " + e.getMessage());
                }
                return FileVisitResult.CONTINUE;
            }
        });

        if (!errors.isEmpty()) {
            fail("Grammar errors found:\n" + String.join("\n", errors));
        }
    }

    @Test
    public void testSingleValidFile() throws Exception {
        Path validFile = Paths.get("src/test/resources/dsl/valid/entity/entity_full.fld");
        if (Files.exists(validFile)) {
            testGrammarFile(validFile.toAbsolutePath().toString());
        }
    }

    @Test
    public void testSingleInvalidFile() throws Exception {
        Path invalidFile = Paths.get("src/test/resources/dsl/invalid/syntax_error/err_unclosed_brace.fld");
        if (Files.exists(invalidFile)) {
            try {
                testGrammarFile(invalidFile.toAbsolutePath().toString());
                fail("Should have detected syntax error");
            } catch (RuntimeException e) {
                assertTrue(e.getMessage().contains("Syntax errors"));
            }
        }
    }

    private void testGrammarFile(String fileName) throws Exception {
        CharStream input = CharStreams.fromReader(new FileReader(fileName));
        FlowaidDSLLexer lexer = new FlowaidDSLLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        FlowaidDSLParser parser = new FlowaidDSLParser(tokens);

        ParseTree tree = parser.flowaidFile();

        if (parser.getNumberOfSyntaxErrors() > 0) {
            throw new RuntimeException("Syntax errors found in: " + fileName);
        }
        assertNotNull("Parse tree should not be null", tree);
    }
}