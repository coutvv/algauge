package com.lomovtsev.alguage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TestLock {

    public static void main(String[] args) throws InterruptedException {
        Lock lock = new ReentrantLock();
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.submit(() -> {
            try {
                lock.lockInterruptibly();
                Thread.sleep(3_000);
            } catch (InterruptedException e) {
                System.out.println("It was interrupted!");
                throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
        });
        Thread.sleep(1_000);
        executorService.shutdownNow();
        System.out.println("Locked once and forever");
        lock.lock();
        System.out.println("unlocked!");
    }
}
