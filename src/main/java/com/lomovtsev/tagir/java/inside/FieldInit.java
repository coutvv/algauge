package com.lomovtsev.tagir.java.inside;

public class FieldInit {
    static final String a = "String a";
    static final String b = "String b".trim();
    static final String c = init();
    static final String d = "String " + "d";
    static final String e = "String e".trim();
    static final String f = "String f";
    
    private static String init() {
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
        System.out.println("e = " + e);
        System.out.println("f = " + f);
        return "String c";
    }

    public static void main(String [] args) {
        
    }
}
