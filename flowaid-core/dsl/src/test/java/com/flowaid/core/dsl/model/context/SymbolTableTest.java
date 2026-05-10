package com.flowaid.core.dsl.model.context;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Optional;

public class SymbolTableTest {

    private static class TestNode extends Node {
        TestNode(String name) {
            super(Range.of(0, 0), new FileMeta("test", "test.fld", "test/test.fld"));
            this.name = name;
        }

        private final String name;

        @Override
        public java.util.List<Node> children() {
            return java.util.Collections.emptyList();
        }

        public String getName() {
            return name;
        }
    }

    @Test
    public void testNewRoot() {
        SymbolTable root = SymbolTable.newRoot();

        assertTrue(root.isRoot());
        assertEquals(Optional.of("root"), root.getScopeName());
        assertTrue(root.getParent() == null);
    }

    @Test
    public void testDefineAndResolve() {
        SymbolTable root = SymbolTable.newRoot();
        TestNode node = new TestNode("testNode");

        root.define("testNode", node);

        assertTrue(root.isDefined("testNode"));
        Optional<Node> resolved = root.resolve("testNode");
        assertTrue(resolved.isPresent());
        assertEquals(node, resolved.get());
    }

    @Test
    public void testResolveNonExistent() {
        SymbolTable root = SymbolTable.newRoot();

        Optional<Node> resolved = root.resolve("nonExistent");

        assertFalse(resolved.isPresent());
    }

    @Test
    public void testChildScope() {
        SymbolTable root = SymbolTable.newRoot();
        SymbolTable child = root.createChildScope("childScope");

        assertFalse(child.isRoot());
        assertEquals(Optional.of("childScope"), child.getScopeName());
        assertEquals(root, child.getParent());
        assertTrue(root.getChildScope("childScope").isPresent());
    }

    @Test
    public void testResolvePath() {
        SymbolTable root = SymbolTable.newRoot();
        root.createChildScope("module");
        TestNode node = new TestNode("testNode");
        root.define("testNode", node);

        Optional<Node> resolved = root.resolvePath(java.util.List.of("testNode"));
        assertTrue(resolved.isPresent());
        assertEquals(node, resolved.get());
    }

    @Test
    public void testResolvePathSingleSegment() {
        SymbolTable root = SymbolTable.newRoot();
        TestNode node = new TestNode("single");
        root.define("single", node);

        Optional<Node> resolved = root.resolvePath(java.util.List.of("single"));
        assertTrue(resolved.isPresent());
        assertEquals(node, resolved.get());
    }

    @Test
    public void testResolvePathEmpty() {
        SymbolTable root = SymbolTable.newRoot();

        assertFalse(root.resolvePath(java.util.List.of()).isPresent());
        assertFalse(root.resolvePath(null).isPresent());
    }

    @Test
    public void testAllSymbols() {
        SymbolTable root = SymbolTable.newRoot();
        root.define("node1", new TestNode("node1"));
        root.define("node2", new TestNode("node2"));

        var symbols = root.allSymbols();

        assertEquals(2, symbols.size());
        assertTrue(symbols.containsKey("node1"));
        assertTrue(symbols.containsKey("node2"));
    }

    @Test
    public void testGetChildScopeNames() {
        SymbolTable root = SymbolTable.newRoot();
        root.createChildScope("child1");
        root.createChildScope("child2");

        var names = root.getChildScopeNames();

        assertEquals(2, names.size());
        assertTrue(names.contains("child1"));
        assertTrue(names.contains("child2"));
    }
}