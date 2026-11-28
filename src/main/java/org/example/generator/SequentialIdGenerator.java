package org.example.generator;

public class SequentialIdGenerator implements IdGenerator {

    private int nextId = 1;

    @Override
    public int generateId() {
        return nextId++;
    }
}