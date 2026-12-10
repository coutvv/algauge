package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day09PeacefulParlorTest {


    @Test
    fun testParsingBoard() {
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
        val fullFixedBoard = """
            F-7#F7
            L7|FJ|
            FJLJFJ
            L7F7L7
            FJ|L7|
            L-J#LJ
        """.trimIndent()
        val board = testPartlyFixBoard(example, partlyFixedBoard, 290521L)

        testFullFixBoard(board, fullFixedBoard, 662985L)
    }

    @Test
    fun smallBoard() {
        val smallBoard = """
            F-7
            |#|
            L-J
        """.trimIndent()

        testPartlyFixBoard(smallBoard, smallBoard, 50104L)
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
        val fixed = """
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
        val fullFixed = """
            F7F-7F7F-7
            |||FJ||L7|
            ||||FJL-J|
            |LJLJF---J
            L--7#L---7
            F--JF-7F7|
            |F7#L7||||
            |||F7|LJLJ
            |||||L---7
            LJLJL----J
        """.trimIndent()
        val partlyFixedBoard = testPartlyFixBoard(origin, fixed, 1853455L)
        testFullFixBoard(partlyFixedBoard, fullFixed, 2663193L)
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

    private fun testPartlyFixBoard(
        origin: String,
        expected: String, expectedCalcTime: Long,
    ): Board {
        val board = parseBoard(origin)
        board.fixPartly()
        assertEquals(expected, board.toString())
        assertEquals(expectedCalcTime, board.calcTime())
        return board
    }

    private fun testFullFixBoard(
        board: Board,
        expected: String, expectedCalcTime: Long,
    ) {
        board.fixFully()
        assertEquals(expected, board.toString())
        assertEquals(expectedCalcTime, board.calcTime())
    }
}
