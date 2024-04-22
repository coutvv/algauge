package com.lomovtsev.tagir.concurrency.collections;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadLocalRandom;

public class BlockingCollections {
}

class CheckSynchronousQueue {
    public static void main(String[] args) {
//        BlockingQueue<String> syncQueue = new SynchronousQueue<>();
        BlockingQueue<String> syncQueue = new ArrayBlockingQueue<>(10);
        Runnable producer = () -> {
            int i = 0;
            while (true) try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1_000));
                String value = String.valueOf(i++);
                syncQueue.put(value);
                System.out.println("added " + value);
            } catch (InterruptedException e) {
            }
        };
        Runnable consumer = () -> {
            while (true) try {

                Thread.sleep(ThreadLocalRandom.current().nextInt(500, 2_000));
                System.err.println("Read: " + syncQueue.take());
            } catch (InterruptedException e) {
            }
        };
        new Thread(consumer).start();
        new Thread(producer).start();
    }

}
