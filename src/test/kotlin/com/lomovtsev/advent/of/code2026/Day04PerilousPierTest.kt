package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day04PerilousPierTest {

    val solution = Day04PerilousPier()
    val neuroslop = NeuroSlop()
    
    @Test
    fun justSomeTests() {
        assertEquals(3, solution.count("rgbrgbrgbr"))
        assertEquals(5, solution.count("o??v???y"))
        assertEquals(4, solution.count("??bg?v??"))

        assertEquals(1, solution.count("rrrrrrrrrr"))
        assertEquals(1, solution.count("??b?????"))
        assertEquals(1, solution.count("???"))
    }

    @Test
    fun solvePart1() {
        val inputs = getInput()
        
        var result = 0
        for (line in inputs) {
            val lineResult = solution.count(line)
//            println("$line - [$lineResult]")
            result += lineResult
        }
        
        println(result)
    }
    
    @Test
    fun solvePart2() {
        
        val s = "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"
        println("test sol: ${solution.count(s)}")

        val barcode = getInput().joinToString("")
        
        val p = solution.count(barcode)
        
        println(p)

        assertEquals(p, neuroslop.count(barcode))
    }


    private fun getInput(): List<String> {
        return Thread.currentThread().contextClassLoader
            .getResourceAsStream("adventOfCode/day04input.txt")!!
            .bufferedReader()
            .use { it.readLines() }
            .filter { it.isNotBlank() }
    }
}
