package com.lomovtsev.advent.of.code2026

data class Dist(val a: Char, val b: Char)

class Day02FulminatingFarmland {
    val prices: Map<Dist, Int>
    val pattern = "roygbv"

    constructor() {
        this.prices = HashMap()
        for (i in pattern.indices) {
            val a = pattern[i]
            for (j in pattern.indices) {
                val b = pattern[j]
                val key = Dist(a, b)
                if (i == j) {
                    prices[key] = 6
                } else if (i < j) {
                    prices[key] = j - i
                } else if (i > j) {
                    prices[key] = pattern.length - i + j
                }
            }
        }
    }

    fun go(program: String): Int {
        var prev = 'r'
        var result = 0
        for (c in program) {
            val key = Dist(prev, c)
            result += prices[key]!!
            prev = c
        }
        
        return result
    }
}

fun main() {
    val input = Thread.currentThread().contextClassLoader
        .getResourceAsStream("adventOfCode/day02input.txt")
        .bufferedReader()
        .use { it.readLines() }
        .filter { it.isNotBlank() }
    val program = input.first()

    val result = Day02FulminatingFarmland().go(program)
    println(result)
}
