package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day03FoggyForestTest {
    @Test
    fun testExample() {
        val tree = """
           #...#
           .....
           .....
           .....
           #...#
        """.trimIndent().split("\n")
        
        val solution = convert(tree)
        
        Assertions.assertEquals(1, solution.resolve())
    }
    @Test
    fun testMuchTree() {
        val tree = """
           #####
           #####
           #####
           #####
           #####
        """.trimIndent().split("\n")

        val solution = convert(tree)

        Assertions.assertEquals(30, solution.resolve())
    }

    @Test
    fun justOne() {
        val tree = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent().split("\n")

        val solution = convert(tree)

        Assertions.assertEquals(1, solution.resolve()) 
    }
    
    @Test
    fun input() {
        val solution = convert(getInput())
        val result = solution.resolve()
        println(result)
        Assertions.assertNotNull(result)
    }


    @Test
    fun testMuchTreeAndSkews() {
        val tree = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent().split("\n")

        val solution = convert(tree)

        Assertions.assertEquals(196, solution.resolveSkew())
    }
    
    @Test
    fun testSkewSimple() {

        val tree = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent().split("\n")

        val solution = convert(tree)

        Assertions.assertEquals(5, solution.resolveSkew())
    }


    @Test
    fun findSkewSolution() {
        val solution = convert(getInput())
        val result = solution.resolveSkew()
        println(result)
        Assertions.assertNotNull(result)
    }
    
    private fun getInput(): List<String> {
        return Thread.currentThread().contextClassLoader
            .getResourceAsStream("adventOfCode/day03input.txt")
            .bufferedReader()
            .use { it.readLines() }
            .filter { it.isNotBlank() }
    }
    

}
