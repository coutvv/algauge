package com.lomovtsev.tagir.sync.primitives;

import java.math.BigInteger;
import java.util.concurrent.CompletableFuture;

public class ComplFuture {
    static BigInteger factorial(int i) {
        BigInteger result = BigInteger.ONE;
        while (i > 1) {
            result = result.multiply(BigInteger.valueOf(i));
            i--;
        }
        return result;
    }

    static BigInteger combinations(int n, int k) {
        var factN = CompletableFuture.supplyAsync(() -> factorial(n));
        var factK = CompletableFuture.supplyAsync(() -> factorial(k));
        var factNMinusK = CompletableFuture.supplyAsync(() -> factorial(n - k));
        return factN.thenCombine(factK, BigInteger::divide)
                .thenCombine(factNMinusK, BigInteger::divide)
                .join();
    }

    public static void main(String[] args) {
        if (combinations(6, 3).equals(BigInteger.valueOf(20))) {
            System.out.println("it's okay");
        }
    }
}
