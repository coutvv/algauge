package com.lomovtsev.algauge

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class StrongPasswordCheckerTest {

    private val checker = StrongPasswordChecker()

    private val examples = mapOf(
        "1337C0d3" to 0,
        "a" to 5,
        "abcdefghiabcdefghiabcdefghiabcdefghi123A" to 20,
        "absABCabs" to 1,
        "Baaabb0" to 1,
        "B1aaa" to 1
    )

    @Test
    fun testExamples() {
        examples.forEach { pass, changes ->
            assertEquals(
                changes,
                checker.strongPasswordChecker(pass),
                "Failed with password: $pass"
            )
        }
    }

}