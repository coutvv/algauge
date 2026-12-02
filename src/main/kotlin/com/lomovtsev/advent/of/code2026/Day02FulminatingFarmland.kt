package com.lomovtsev.advent.of.code2026

data class Dist(val a: Char, val b: Char)

class Day02FulminatingFarmland {
    val prices: Map<Dist, Int>
    val pattern = "roygbv"
    val map = pattern.mapIndexed { index, s -> s to index }.toMap()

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

    fun goMax(program: String): Int {
        val letters = HashMap<Char, Int>()
        for (c in program) {
            letters[c] = letters.getOrDefault(c, 0) + 1
        }
        var result = 0
        var cur = 'r' // how to find next best letter ? by pattern!
        while (letters.isNotEmpty()) {
            if (letters.contains(cur) && letters[cur]!! > 0) {
                result += letters.getOrDefault(cur, 0) * 6
                letters.remove(cur)
            } else { // switch
                val next = findNextLetter(cur, letters)
                val key = Dist(cur, next)
                result += prices[key]!!
                val updatedValue = letters[next]!! - 1
                if (updatedValue == 0) {
                    letters.remove(next)
                } else {
                    letters[next] = updatedValue
                }
                cur = next
            }
        }
        return result
    }

    private fun findNextLetter(cur: Char, letters: Map<Char, Int>): Char {
        val curIndex = map[cur]!!
        for (delta in 5 downTo 0) {
            val nextIndex = (curIndex + delta) % pattern.length
            val next = pattern[nextIndex]
            if (letters.containsKey(next) && letters[next]!! > 0) {
                return next
            }
        }
        throw error("not found shit")
    }
}

fun main() {
    val input = Thread.currentThread().contextClassLoader
        .getResourceAsStream("adventOfCode/day02input.txt")
        .bufferedReader()
        .use { it.readLines() }
        .filter { it.isNotBlank() }
    val program = input.first()
    val solution = Day02FulminatingFarmland()
    val result = solution.go(program)
    println(result)
    val maxRes = solution.goMax(program)
    println("MAXXXING is $maxRes")
    println("${solution.goMax("groovyyoyo") } = 55")
    println("${solution.goMax("roygbvroygbvroygbv") } = 103")
}
