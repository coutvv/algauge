package com.lomovtsev.advent.of.code2026

@Suppress("RECEIVER_NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
fun main() {
    val input = Thread.currentThread().contextClassLoader
        .getResourceAsStream("adventOfCode/day01input.txt")
        .bufferedReader()
        .use { it.readLines() }
        .filter { it.isNotBlank() }
        .map { Integer.parseInt(it) }
    val res = input.toList().groupBy { it }.mapValues { it.value.size }
        .toList()
        .sortedByDescending { it.second }

    val most = res.take(3).map { it.first }
    println("Most values: $most")
    println("Most answer: ${most.mult()}")

    val least = res.takeLast(3).map { it.first }
    println("Least values: $least")
    println("Least answer: ${least.mult()}")

}

fun List<Int>.mult(): Long {
    var result = 1L
    for (it in this) {
        result *= it
    }
    return result
}
