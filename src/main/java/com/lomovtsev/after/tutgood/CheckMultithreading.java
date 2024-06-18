package com.lomovtsev.after.tutgood;

public class CheckMultithreading {

    public static void main(String[] args) throws InterruptedException {
        
        var w = new Wrapper();
        Runnable r = () -> {
            for (int i = 0; i < 10_000_000; i++) {
                w.increment();
            }
            System.out.println(w.i);
        };

        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(w.i);
        
    }
}


class Wrapper {
    public volatile int i;
    
    public synchronized void increment() {
        i++;
    }
}
