package com.lomovtsev.advent.of.code2026

@Suppress("RECEIVER_NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
fun main() {
    val input = Thread.currentThread().contextClassLoader
        .getResourceAsStream("adventOfCode/day01input.txt")
        .bufferedReader()
        .use { it.readLines() }
        .map { it -> Integer.parseInt(it) }
    val res = input.toList().groupBy { it }.mapValues { it.value.size }
        .toList()
        .sortedByDescending { it.second }
    
    println("Maxxing values")
    println(res[0])
    println(res[1])
    println(res[2])
    
    println("Max: " + res[0].first * res[2].first * res[1].first)
    
    println("Minimum values")
    println(res[res.lastIndex])
    println(res[res.lastIndex-1])
    println(res[res.lastIndex-2])
    
    println("Min: " + res[res.lastIndex].first * res[res.lastIndex-2].first * res[res.lastIndex-1].first )
    
}
