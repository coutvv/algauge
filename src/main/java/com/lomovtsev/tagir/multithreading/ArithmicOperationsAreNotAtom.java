package com.lomovtsev.tagir.multithreading;

import java.util.stream.Stream;

public class ArithmicOperationsAreNotAtom {
    public static void main(String[] args) throws InterruptedException {
        var c = new Counter();
        Runnable r = () -> {
            for (int i = 0; i < 1_000_000; i++) {
                c.x++;
            }
        };

        var threads = Stream.generate(() -> new Thread(r))
                .limit(10)
                .peek(Thread::start)
                .toList();
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println(c.x);
    }

}

class Counter {
    volatile int x = 0;
}
