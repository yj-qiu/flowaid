package com.flowaid.core.dsl.test;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class TestGrammar {
    public static void main(String[] args) throws Exception {
        Files.walkFileTree(
                Paths.get("E:\\Code\\flowaid\\flowaid-core\\dsl\\src\\test\\.flowaid\\modules"),
                new SimpleFileVisitor<>() {
                    @Override
                    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                        try {
                            File file1 = file.toFile();
                            if (file1.getName().endsWith(".intention")) {
                                return FileVisitResult.CONTINUE;
                            }
                            testGrammar(file1.getAbsolutePath());
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                        return FileVisitResult.CONTINUE;
                    }
                });
    }

    private static void testGrammar(String fileName) throws Exception {
        System.out.println("Testing: " + fileName);

        CharStream input = CharStreams.fromReader(new FileReader(fileName));
        FlowaidDSLLexer lexer = new FlowaidDSLLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        FlowaidDSLParser parser = new FlowaidDSLParser(tokens);

        ParseTree tree = parser.flowaidFile();

        System.out.println("Parse tree:");
        System.out.println(tree.toStringTree(parser));

        if (parser.getNumberOfSyntaxErrors() > 0) {
            System.out.println("\n[FAILED] Syntax errors found!");
//            System.exit(1);
        } else {
            System.out.println("\n[SUCCESS] File conforms to grammar!");
        }
    }
}