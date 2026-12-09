package com.lomovtsev.advent.of.code2026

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
    val solution = Day09PeacefulParlor()

    @Test
    fun testParsingBoard() {
        val exampleBoard = parseBoard(example)
        
        println(exampleBoard)
    }
}
