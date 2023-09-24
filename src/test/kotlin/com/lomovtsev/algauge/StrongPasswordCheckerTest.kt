package com.lomovtsev.algauge

import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*

class StrongPasswordCheckerTest {

    private val checker = StrongPasswordChecker()

    @Test
    fun testStrongPassword() {
        val strongPassword = "1337C0d3"

        assertEquals(
            0,
            checker.strongPasswordChecker(strongPassword)
        )
    }

    @Test
    fun testWeakSizePassword() { // TODO: fix it
        val pass = "a"

        assertEquals(
            5,
            checker.strongPasswordChecker(pass)
        )
    }

    @Test
    fun testWeakLargeSizePassword() { // TODO: fix it
        val pass = "abcdefghiabcdefghiabcdefghiabcdefghi123A"

        assertEquals(
            20,
            checker.strongPasswordChecker(pass)
        )
    }
}