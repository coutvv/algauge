package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day11SprawlingWarehouseTest {
    val example = """
        acc = acc + 48 if acc < 460
        acc = 1538 - acc
        acc = 2109 - acc if acc > 1055
        acc = acc + 513
        acc = acc + -8 if acc > 1554
        acc = 3937 - acc
        acc = 4773 - acc if acc > 2385
        acc = acc + 1 if acc > 2380
        acc = 4765 - acc if acc < 2382
        acc = acc + -1 if acc < 2384
        acc = 4769 - acc if acc < 2385
        acc = acc + -359
    """.trimIndent()

    @Test
    fun findLocationId() {

        val program = parseProgram(example)

        assertEquals(3545L, program.findLocationId(2026))
    }

    @Test
    fun solvePart01() {
        val input = getAdventInput("day11input.txt").filter { it.isNotBlank() }.joinToString("\n")

        val program = parseProgram(input)

        println(program.findLocationId(2026))
    }

}
