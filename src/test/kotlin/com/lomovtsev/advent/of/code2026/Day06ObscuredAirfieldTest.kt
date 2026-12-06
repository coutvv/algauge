package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day06ObscuredAirfieldTest {
    val solution = Day06ObscuredAirfield()
    val example = """
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
    """.trimIndent()
    
    @Test
    fun mid() {
        val result = solution.mid(example)
        
        assertEquals(6, result)
    }

}
