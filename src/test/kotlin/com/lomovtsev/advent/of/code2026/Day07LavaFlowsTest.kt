package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day07LavaFlowsTest {
    val example = """
        A is at 10606,13707
        B is +17,-161 from A
        C is -91,+60 from D
        E is at 10379,13888
        G is +0,-0 from H
        SHOVEL is between F and C
        F is at 9960,13817
        D is between E and B
    """.trimIndent()

    val solution = Day07LavaFlows()

    @Test
    fun findShovelExample() {
        val result = solution.findShovel(example)

        assertEquals(Point(10185, 13797), result)
    }

    @Test
    fun solvePart01() {
        val input = getAdventInput("day07input.txt").joinToString("\n")
        val result = solution.findShovel(input)
        
        println("result is $result")
    }

    private fun getInput(): String {

        return Thread.currentThread().contextClassLoader
            .getResourceAsStream("adventOfCode/day07input.txt")!!
            .bufferedReader()
            .use { it.readLines().filter { it.isNotEmpty() }.joinToString(separator = "\n") }
    }
}
