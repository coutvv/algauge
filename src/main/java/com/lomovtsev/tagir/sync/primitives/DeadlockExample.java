package com.lomovtsev.tagir.sync.primitives;

import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class DeadlockExample {

    public static void printCpuId() {
        long pid = ProcessHandle.current().pid();
        System.out.println(pid);
    }

    public static void main(String[] args) throws InterruptedException {
        var in = new ArrayDeque<>(Arrays.asList("foo", "bar", "baz"));
        var out = new ArrayDeque<>(Arrays.asList("foo", "bar", "baz"));
        printCpuId();
        var t1 = new Thread(() -> {
            System.out.println("Thread 1 started");
            for (int i = 0; i < 100_000; i++) {
//                System.out.println("Thread 1: " + i);
                transfer(in, out);
            }
        });
        var t2 = new Thread(() -> {
            System.out.println("Thread 2 started");
            for (int i = 0; i < 100_000; i++) {
//                System.out.println("Thread 2: " + i);
                transfer(out, in);
            }
        });

        System.out.println("Started");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Finished");
    }

    /**
     * Как можно пофиксить?
     *  1. Блокаться на одном объекте
     *  2. Установить однозначный порядок блокировки
     */
    static void transfer(Queue<String> in, Queue<String> out) {
        synchronized (in) {
            synchronized (out) {
                String msg = in.poll();
                if (msg != null) {

                    out.add(msg);
                }
            }
        }
    }
}
