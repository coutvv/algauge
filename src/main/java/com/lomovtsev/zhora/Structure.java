package com.lomovtsev.zhora;

public record Structure(
        long data,
        boolean flag,
        String name
) {

    void method() {

    }

    long getData() {
        return data;

    }

    public static void main(String[] args) {
        Structure record = new Structure(1, false, "name");
        record.data(); // getter

        record.hashCode();
        Dyatel dyatel = new Dyatel();

        System.out.println(record.toString());
        System.out.println(dyatel);
    }
}

