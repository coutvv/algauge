package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day10IcyExpanseTest {

    val example = """
        ###################
        #@#...#@....#@....#
        #.#.#.#.###.#.#####
        #...#.#.#.#.#.#...#
        #.#####.#.#.#.#.#.#
        #....S#...#S#...#S#
        ###################
    """.trimIndent()

    @Test
    fun exampleTest() {
        val regions = parseRegions(example)
        assertEquals(3, regions.size)
        
        var result = 1
        for (region in regions) {
            result *= region.minimumSteps()
        }
        assertEquals(48384, result)
    }
   

}
