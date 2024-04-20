package com.lomovtsev.tagir.sync.primitives;

import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

public class AtomicCompareAndSet {
}

/**
 * alternative to AtomicBoolean
 */
class Doer {
    private volatile int flag = 0;
    private static final AtomicIntegerFieldUpdater<Doer> FLAG_UPDATER = AtomicIntegerFieldUpdater.newUpdater(
            Doer.class, "flag"
    );
    
    void doOnce(Runnable action) {
        if (FLAG_UPDATER.compareAndSet(this, 0, 1)) {
            action.run();
        }
    }
    
    public static void main(String[] args) throws InterruptedException, ExecutionException {
//        executorThreads();
        complFutureThreads();
    }
    
    static void executorThreads() throws ExecutionException, InterruptedException {
        AtomicReference<Doer> doer = new AtomicReference<>();
        AtomicInteger count = new AtomicInteger();
        Runnable r = () -> doer.get().doOnce(count::incrementAndGet);
        ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
        for (int i = 0; i < 100; i++) {
            count.set(0);
            doer.set(new Doer());
            var futures = Stream.generate(() -> executor.submit(r))
                    .limit(Runtime.getRuntime().availableProcessors())
                    .toList();
            for (Future<?> f : futures) {
                f.get();
            }
            if (count.get() != 1) {
                System.out.println("oops");
            }
        }
        executor.shutdown();
    }
    
    static void complFutureThreads() throws ExecutionException, InterruptedException {
        AtomicReference<Doer> doer = new AtomicReference<>();
        AtomicInteger count = new AtomicInteger();
        Runnable r = () -> doer.get().doOnce(count::incrementAndGet);
        for (int i = 0; i < 100; i++) {
            count.set(0);
            doer.set(new Doer());
            var futures = Stream.generate(() -> CompletableFuture.runAsync(r))
                    .limit(Runtime.getRuntime().availableProcessors())
                    .toList();
            for (Future<?> f : futures) {
                f.get();
            }
            if (count.get() != 1) {
                System.out.println("oops");
            }
        }
    }
    
    static void simpleThreads() throws InterruptedException {
        var doer = new Doer();

        var latch = new CountDownLatch(1);
        Runnable r = () -> {
            try {
                latch.await();
            } catch (InterruptedException e) {
            }
            doer.doOnce(() -> System.out.println("just once running " + Thread.currentThread().getName()));
        };
        int numThreads = Runtime.getRuntime().availableProcessors();
        List<Thread> threads = Stream.generate(() -> new Thread(r)).limit(numThreads)
                .peek(Thread::start)
                .toList();
        latch.countDown();
        for (Thread t: threads) {
            t.join();
        }
    }
} 
