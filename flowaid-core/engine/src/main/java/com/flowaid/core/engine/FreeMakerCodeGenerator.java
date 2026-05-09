package com.flowaid.core.engine;

public class FreeMakerCodeGenerator implements CodeGenerator {

    @Override
    public GenerationPlan plan() {
        return null;
    }

    @Override
    public byte[] generate(String fileId) {
        return new byte[0];
    }
}