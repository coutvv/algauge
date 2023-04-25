package com.lomovtsev.alguage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

public class OneThread {

    private static synchronized int factorial(int val) throws Exception {

        if (val > 13) {
            throw new IllegalArgumentException("too much value");
        }
        if (val < 0) {
            throw new IllegalArgumentException("incorrect value");
        }
        if (val == 0) {
            return 1;
        } else {
            return val * factorial(val - 1);
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(factorial(10));

        var shit = new ConditionShit();
        new Thread(() -> {
            try {
                shit.waitForIt();
                System.out.println("hey hey I'm awake!!!");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
        Thread.sleep(3_000);
        shit.awakeForIt();
        Thread.sleep(1_000);
        System.out.println("the end");

        var tl = new ThreadLocal<Integer>();
    }
}

class ConditionShit {
    private boolean condition = false;

    synchronized void waitForIt() throws InterruptedException {
        while(!condition) {
            wait();
        }
    }

    synchronized void awakeForIt() {
        condition = true;
        notifyAll();
    }
}
