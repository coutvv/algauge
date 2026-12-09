package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day08WordPassTest {
    
    val example = """
        Seed: abcde
        Password start: 60
        Password length: 8
    """.trimIndent()
    
    val solution = Day08WordPass()
    
    @Test
    fun solveExample() {
        
        val result = solution.solvePart01(example)
        
        assertEquals("dceacbed", result)
    }
    
    @Test
    fun profileSolution() {
        val sss = """
            Seed: abcde
            Password start: 10000000
            Password length: 8
        """.trimIndent()
        val result = solution.solveAndReturn(sss)
        val whole = result.lines.joinToString("")
        val pepe = whole.split("abcde")
        println(result)
        
    }
    
    @Test
    fun solvePart01() {
        val input = getAdventInput("day08input.txt").filter { it.isNotEmpty() }
            .joinToString("\n")
        
        val result = solution.solvePart01(input)
        
        println("result is $result")
    }

    @Test
    fun testReadSeedContinue() {
        val passBuilder = PassBuilder(mutableListOf("fuckyou", "asshole", "mother"))
        
        val r = passBuilder.readSeedContinue(4, 13)
        assertEquals("youassholemot", r)
    }
    
    @Test
    fun solveAlternatively() {

        val input = getAdventInput("day08input.txt").filter { it.isNotEmpty() }
            .joinToString("\n")

        val result = solution.solveAlternatively(input, 10_000_0)

        println("result is $result") 
    }
}
