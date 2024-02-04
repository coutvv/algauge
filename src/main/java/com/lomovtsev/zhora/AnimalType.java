package com.lomovtsev.zhora;

import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public enum AnimalType {
    BEASTS(1),
    BIRDS(2),
    DINOSAURS(3),
    SEAFOOD(4)
    ;

    final long number;

    AnimalType(long number) {
        this.number = number;
    }

    static ExecutorService exec = Executors.newFixedThreadPool(2);

    public static void main(String[] args) {
        AnimalType animalType = AnimalType.BEASTS;
        var o = new Object();

        var tailly = new Node(1, null);
        var middle = new Node(2, tailly);
        var head = new Node(3, middle);

        var node = head;
        while (node != null) {
            System.out.println(node.value);
            node = node.next;
        }

        exec.submit(() -> {
            try {
                Thread.sleep(3_000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("in the parrallle thread!!!");
        });



        System.out.println("i'm in the main thread");
        try {
            Thread.sleep(7_000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        exec.shutdown();
    }
}

class Node {
    final Integer value;
    final Node next;

    Node(Integer value, Node next) {
        this.value = value;
        this.next = next;
    }
}