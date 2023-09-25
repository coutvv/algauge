package com.lomovtsev.algauge

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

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
    fun testWeakSizePassword() {
        val pass = "a"

        assertEquals(
            5,
            checker.strongPasswordChecker(pass)
        )
    }

    @Test
    fun testWeakLargeSizePassword() {
        val pass = "abcdefghiabcdefghiabcdefghiabcdefghi123A"

        assertEquals(
            20,
            checker.strongPasswordChecker(pass)
        )
    }

    @Test
    fun testWeakLetterPassword() {
        val pass = "absABCabs"

        assertEquals(1, checker.strongPasswordChecker(pass))
    }

    @Test
    fun testRowRulePassword() {
        assertEquals(1, checker.strongPasswordChecker("Baaabb0"))
    }

    @Test
    fun testDifficultRowAddRulePass() { // TODO: fix difficult cases
        assertEquals(
            1,
            checker.strongPasswordChecker("B1aaa")
        )
    }
}