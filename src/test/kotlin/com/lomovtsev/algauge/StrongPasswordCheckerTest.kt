package com.lomovtsev.algauge

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.TestFactory

class StrongPasswordCheckerTest {

    private val checker = StrongPasswordChecker()


    @TestFactory
    fun testMine() = mapOf(
        "1337C0d3" to 0,
        "a" to 5,
        "abcdefghiabcdefghiabcdefghiabcdefghi123A" to 20,
        "absABCabs" to 1,
        "Baaabb0" to 1,
        "B1aaa" to 1,
        "B1aaaa" to 1,
        "B1aaaaaaaaaaaaaaaaaaaaaaaa" to 12,
        "1Abababcaaaabababababa" to 2,
        "1234567890123456Baaaa" to 2,
    ).map { (pass, expected) ->
        DynamicTest.dynamicTest("$expected changes for pass: $pass") {
            assertEquals(expected, checker.strongPasswordChecker(pass))
        }
    }

}