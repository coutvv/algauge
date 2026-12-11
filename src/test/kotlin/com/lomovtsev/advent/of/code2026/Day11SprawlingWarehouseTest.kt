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
    fun findRootOfLocation() {
        val program = parseProgram(example)

        val expected = listOf<Long>(
            412, 415, 416, 421, 422, 423, 424, 429, 430, 433, 438, 441, 442, 447,
            448, 449, 450, 455, 456, 459, 460, 463, 464, 469, 470, 471, 472, 477,
            478, 481, 486, 489, 490, 495, 496, 497, 498, 503, 504, 507
        )
        assertRootAreSources(program, expected, 2026)
        program.showLocations(expected)

        val actual = program.findAllRoots(2026)
        assertRootAreSources(program, actual, 2026)

        assertEquals(expected, actual)
    }

    @Test
    fun solvePart01() {
        val input = getAdventInput("day11input.txt").filter { it.isNotBlank() }.joinToString("\n")

        val program = parseProgram(input)

        println(program.findLocationId(2026))
    }

    private fun assertRootAreSources(program: Program, roots: List<Long>, result: Long) {
        roots.forEach { root ->
            assertEquals(result, program.findLocationId(root))
        }
    }

    @Test
    fun solvePart02() {
        val input = getAdventInput("day11input.txt").filter { it.isNotBlank() }.joinToString("\n")

        val program = parseProgram(input)

        val roots = program.findRootOf(2026)
        val justHundredVariants = roots.map { it.random() }.subList(0, 100)
        assertRootAreSources(program, justHundredVariants, 2026)
        val result = roots.sumOf { it.last - it.first + 1 }
        println(result)
    }

    @Test
    fun testMergeRanges() {
        val rs = listOf(LongRange(0, 7), LongRange(9, 11))

        val merged = mergeRanges(rs)

        assertEquals(2, merged.size)

        val sosedi = listOf(LongRange(0, 7), LongRange(8, 11))
        val mergeSosedi = mergeRanges(sosedi)
        assertEquals(1, mergeSosedi.size)
        assertEquals(LongRange(0, 11), mergeSosedi.first())

        val longSameStart = mergeRanges(
            listOf(LongRange(0, 11), LongRange(0, 3))
        )
        assertEquals(LongRange(0, 11), longSameStart.first())

        val fuck = listOf(
            LongRange(2393, 2393),
            LongRange(2380, 2380),
            LongRange(2389, 2390),
            LongRange(2383, 2384),
        )
        val mergeFuck = mergeRanges(fuck)
        assertEquals(2380, mergeFuck.first().first)
    }
}
