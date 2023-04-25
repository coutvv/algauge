package com.lomovtsev.alguage;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class TestCompletableFuture {
    public static void main2(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(() -> {
            waitForIt(1_000);
            return "fuck";
        });
        System.out.println("start another");
        var another = stringCompletableFuture.thenApply(result -> {
            waitForIt(1_000);
            return result + " it";
        });
        System.out.println("pass another");
        var first = stringCompletableFuture.get();
        System.out.println("start post getting");
        var syncRes = stringCompletableFuture.thenApply(res -> {
            waitForIt(7_000);
            return res + "oh my goooooooooooooood!";
        });
        System.out.println("finish post getting");
        System.out.println(another.get());
    }

    public static void waitForIt(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        var taskA = CompletableFuture.supplyAsync(() -> {
            waitForIt(1_000);
            return "fuck";
        });

        var taskB = CompletableFuture.supplyAsync(() -> {
            waitForIt(2_000);
            return "you";
        });
        var taskC = CompletableFuture.supplyAsync(() -> {
            waitForIt(3_000);
            return "bitch";
        });
        CompletableFuture<Object> commonTask = CompletableFuture.anyOf(taskA, taskB, taskC);
        Object o = commonTask.get();
        System.out.println(o);
        System.out.println(taskB.get());
        System.out.println(taskC.get());
    }
}
