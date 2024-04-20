package com.lomovtsev.tagir.multithreading;

public class VolatileWriteHbRead {

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 100_000; i++) {
            var foo = new Foo();
            var t1 = new Thread(() -> {
                foo.x = 1;
                foo.y = 1;
            });
            final int is = i;
            var t2 = new Thread(() -> {
                while (foo.y != 1);
                System.out.println(foo.x + " " + is);
                if (foo.x == 0) {
                    System.out.println("Fuck it!");
                }
            });
            t1.start(); t2.start();
            t1.join(); t2.join();
            
        }
    }
}

class Foo {
    int x = 0;
    volatile int y = 0;
}
