package com.lomovtsev.tagir.java.inside;

public class ClassInit {
    public static void main(String[] args) throws NoSuchMethodException {
        System.out.println("class: " + InitTest.class);
        InitTest[] data = new InitTest[10];
        System.out.println("array has created");
        System.out.println(InitTest.class.getDeclaredConstructor());
        try {
            System.out.println(new InitTest());
        } catch (Throwable t) {
            t.printStackTrace();
            try {
                System.out.println(new InitTest());
            } catch (Throwable t2) {
                t2.printStackTrace();
            }
        }
    }
}

class InitTest {
    static {
        System.out.println("INITIALIZED");
        if (true) throw new IllegalArgumentException();
    }
}
