package com.flowaid.core.dsl.parser;

public class DslException extends RuntimeException {
    private final int line;
    private final int column;

    public DslException(String message) {
        super(message);
        this.line = -1;
        this.column = -1;
    }

    public DslException(String message, int line, int column) {
        super(message + " at line " + line + ", column " + column);
        this.line = line;
        this.column = column;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }
}
