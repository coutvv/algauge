package com.lomovtsev.zhora;

import com.lomovtsev.zhora.sub.Parent;

public class Check {
    String name = "check";
    
    Check() {
        this.name = "fuck";
        System.out.println(name);
    }
    {
        System.out.println("eh" + name);
    }
    public static synchronized void main(String... args) {
        System.out.println(0.0 / 0.0);
        System.out.println(017);
        System.out.println(82__000__000);
    }
}

class Child extends Parent {
    static void meh() {
//        Child c = new Child();
//        c.fuck(); // has access, because inside extended class
//        c.shit(); // no access 
//        Parent p = new Parent();
//        p.fuck(); // no access on reference 
//        p.shit();
    }
}

record Song(String lyrics, Integer i) {
    Song {
        // this is compact constructor!
        System.out.println("trash!");
    }
}

record March() {
    int roll(Song s) {
        return switch (s) {
            case null -> 2;
            case Song(var q, var p) -> 1;
            default -> 3;
        };
    }
}
