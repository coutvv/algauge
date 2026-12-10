package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day09PeacefulParlorTest {
    val example = """
        ...#..
        ......
        F...F.
        L..7..
        ......
        ...#..
    """.trimIndent()
    val partlyFixedBoard = """
        F-7#F7
        L.....
        F..JF.
        L..7..
        F.....
        L-J#LJ
    """.trimIndent()

    @Test
    fun testParsingBoard() {
        val exampleBoard = parseBoard(example)
        exampleBoard.fixPartly()
        assertEquals(partlyFixedBoard, exampleBoard.toString())
        val calcTime = exampleBoard.calcTime()
        assertEquals(290521, calcTime)
    }

    @Test
    fun smallBoard() {
        val smallBoard = """
            F-7
            |#|
            L-J
        """.trimIndent()
        
        testBoard(smallBoard, smallBoard, 50104L)
    }
    
    @Test
    fun testLargeBrokenBoard() {
        val origin = """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
        """.trimIndent()
        val fixed ="""
            F7F-.....7
            |||F..|L..
            ..||FJL-..
            ...LJF-..J
            L..7#L..-7
            F..JF-.F7|
            |F7#L..|||
            |||F...JLJ
            ||||..---7
            LJLJL----J
        """.trimIndent()
        testBoard(origin, fixed, 1853455L)
    }
    
    @Test
    fun solvePart01() {
        val input = getAdventInput("day09input.txt").filter { it.isNotBlank() }
            .joinToString("\n")

        val board = parseBoard(input)
        board.fixPartly()
        val result = board.calcTime()
        
        assertEquals(8019015902L, result)
    }
    
    private fun testBoard(origin: String, expected: String, expectedCalcTime: Long) {
        val board = parseBoard(origin)
        board.fixPartly()
        assertEquals(expected, board.toString())
        assertEquals(expectedCalcTime, board.calcTime())
    }
}
