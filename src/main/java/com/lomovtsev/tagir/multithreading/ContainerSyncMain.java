package com.lomovtsev.tagir.multithreading;

import java.util.ArrayList;
import java.util.List;

public class ContainerSyncMain {
    public static void main(String[] args) throws InterruptedException {
        Container c = new Container();
        Runnable foo = () -> {
            for (int i = 0; i < 100_000; i++) {
                c.add("foo");
            }
        };
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            var thread = new Thread(foo);
            thread.start();
            threads.add(thread);
        }
//        for (Thread thread: threads) {
//            thread.join();
//        }
        while (c.size() < 1_000_000) {
//            Thread.sleep(1_0);
        }
        System.out.println(c.size() );
    }
}

class Container {
    final List<String> container = new ArrayList<>();
    
    synchronized void add(String s) {
        container.add(s);
    }
    
    int size() {
        return container.size();
    }
}
