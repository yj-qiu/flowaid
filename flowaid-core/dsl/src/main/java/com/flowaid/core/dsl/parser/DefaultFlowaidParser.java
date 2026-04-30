package com.flowaid.core.dsl.parser;

import com.flowaid.core.dsl.antlr4.FlowaidDSLLexer;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.*;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DefaultFlowaidParser implements FlowaidParser {

    private final FlowaidDSLVisitorImpl visitor;

    public DefaultFlowaidParser() {
        this.visitor = new FlowaidDSLVisitorImpl();
    }

    @Override
    public FlowaidFile parse(Path path) {
        try {
            String content = Files.readString(path);
            return parse(content);
        } catch (IOException e) {
            throw new DslException("Failed to read file: " + path, -1, -1);
        }
    }

    @Override
    public FlowaidFile parse(String content) {
        CharStream charStream = CharStreams.fromString(content);
        FlowaidDSLLexer lexer = new FlowaidDSLLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        FlowaidDSLParser parser = new FlowaidDSLParser(tokens);
        ParseTree tree = parser.flowaidFile();

        if (parser.getNumberOfSyntaxErrors() > 0) {
            throw new DslException("Syntax errors found in DSL", -1, -1);
        }

        return visitor.visit(tree);
    }

    @Override
    public ModuleFile parseModule(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof ModuleFile moduleFile)) {
            throw new DslException("Expected ModuleFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return moduleFile;
    }

    @Override
    public ServiceFile parseService(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof ServiceFile serviceFile)) {
            throw new DslException("Expected ServiceFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return serviceFile;
    }

    @Override
    public EntityFile parseEntity(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof EntityFile entityFile)) {
            throw new DslException("Expected EntityFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return entityFile;
    }

    @Override
    public ControllerFile parseController(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof ControllerFile controllerFile)) {
            throw new DslException("Expected ControllerFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return controllerFile;
    }

    @Override
    public EnumFile parseEnum(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof EnumFile enumFile)) {
            throw new DslException("Expected EnumFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return enumFile;
    }

    @Override
    public UtilFile parseUtil(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof UtilFile utilFile)) {
            throw new DslException("Expected UtilFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return utilFile;
    }

    @Override
    public ComponentFile parseComponent(Path path) {
        FlowaidFile file = parse(path);
        if (!(file instanceof ComponentFile componentFile)) {
            throw new DslException("Expected ComponentFile but got: " + file.getClass().getSimpleName(), -1, -1);
        }
        return componentFile;
    }
}