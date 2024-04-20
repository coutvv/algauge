package com.lomovtsev.tagir.sync.primitives;


public class LiveLock {
    
    void getLocks12(Lock lock1, Lock lock2) {
        lock1.lock();
        while (lock2.isLocked()) {
            lock1.unlock();
            sleep();
            System.out.println("12 locked");
            lock1.lock();
        }
        lock2.lock();
    }
    
    void getLocks21(Lock lock1, Lock lock2) {
        lock2.lock();
        while (lock1.isLocked()) {
            lock2.unlock();
            sleep();
            System.out.println("21 locked");
            lock2.lock();
        }
        lock1.lock();
    }
    
    private static void sleep() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        var lockA = new Lock();
        var lockB = new Lock();
        var liveLock = new LiveLock();
        var thread1 = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                liveLock.getLocks12(lockA, lockB);
            }
            
        });
        var thread2 = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                liveLock.getLocks21(lockA, lockB);
            }
        });
        thread1.start(); thread2.start();
        thread1.join(); thread2.join();
    }

    static class Lock {
        private volatile boolean locked;
        public void lock() {
            locked = true;
        }
        
        public void unlock() {
            locked = false;    
        }
        
        public boolean isLocked() {
            return locked;
        }
    }
}
