package com.lomovtsev.tagir.sync.primitives;

import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;

public class ClassloadDeadLock {
    static {
        DeadlockExample.printCpuId();
        int sum = IntStream.range(0, 10_000).parallel()
                .map(new IntUnaryOperator() { // deadlocked by lambda
                    @Override
                    public int applyAsInt(int operand) {
                        return operand * 2;
                    }
                }).sum();
        System.out.println("done: " + sum);
    }

    public static void main(String[] args) {
        
    }
}
