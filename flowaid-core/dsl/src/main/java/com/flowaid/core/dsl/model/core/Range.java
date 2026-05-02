package com.flowaid.core.dsl.model.core;

import org.antlr.v4.runtime.Token;

public record Range(int line, int column) {

    public static Range of(int line, int column) {
        return new Range(line, column);
    }

    public static Range fromAntlr(Token token) {
        return new Range(token.getLine(), token.getCharPositionInLine());
    }

    @Override
    public String toString() {
        return line + ":" + column;
    }
}
