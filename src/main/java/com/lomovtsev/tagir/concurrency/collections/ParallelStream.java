package com.lomovtsev.tagir.concurrency.collections;

import java.util.List;

public class ParallelStream {
    public static void main(String[] args) {
        var list = List.of("a", "b", "c", "d", "e");
        int hash = list.parallelStream()
                .mapToInt(String::hashCode)
                .reduce(1, (a,b) -> a * 31 + b);

        System.out.println(hash);
        System.out.println(list.hashCode());
    }
}
