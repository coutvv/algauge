package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day05RhythmicFactoryTest {

    @Test
    fun simpleTest() {
        val solution = Day05RhythmicFactory("[9] [*9] [/2] [1->9] [oct] [bksp]")
        assertEquals(4268L, solution.solve())
    }

    @Test
    fun myInput() {

        val solution = Day05RhythmicFactory("[bksp] [0->3] [*6] [7] [oct] [*8] [1] [1->9] [/2]")
        println("ANSWER: ${solution.solve()}")
    }
}
