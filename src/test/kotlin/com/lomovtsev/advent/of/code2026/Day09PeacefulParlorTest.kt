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
    }
}
