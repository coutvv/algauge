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
        
        var result = 1
        val mins = regions[0].map { region -> region.minimumSteps() }
        for (min in mins) {
            result *=  min
        }
        
        assertEquals(1, regions.size)
        assertEquals(listOf(8, 8, 12), mins)
        assertEquals(8 * 8 * 12, result)
    }
    
    val largeExample = """
        ###################
        #@#...#@....#@....#
        #.#.#.#.###.#.#####
        #...#.#.#.#.#.#...#
        #.#####.#.#.#.#.#.#
        #....S#...#S#...#S#
        ###################

        #########################
        #@..#.#@....#@..#.#@....#
        #.###.#.#####.#.#.#####.#
        #.....#.#...#.#.#.#.#...#
        #####.#.#.###.###.#.#.###
        #....S#....S#....S#....S#
        #########################

        #########################
        #@..#...#@....#.#@......#
        #.#.#.#.#.#####.#.#.#####
        #.#...#.#.#.....#.#.....#
        #.#######.#.###.#.#####.#
        #...#...#.#...#.#.#...#.#
        #.#.#.###.###.#.#.###.#.#
        #.#....S#.....#S#...#..S#
        #########################
    """.trimIndent()
    
    @Test
    fun testLargeExample() {
        val result = solveDay10Part01(largeExample)
        assertEquals(48384, result)
    }
    
    @Test
    fun solvePart01() {
        val input = getAdventInput("day10input.txt").joinToString("\n")
        val result = solveDay10Part01(input)
        
        println(result)
        assertEquals(43687987200, result)
    }
   

}
