package com.lomovtsev.alguage;

public class Meh {
    public static void main(String[] args) {
        System.out.println(SupValue.A);
        throw new Error();
    }
}

enum SupValue {
    A(1), B(2), C(3);
    SupValue(int i) {
        System.out.println(i);
    }

    static {
        System.out.println("static");
    }
}