package com.lomovtsev.algauge

import kotlin.math.abs

class DivideTwoInts {
    fun divide(dividend: Int, divisor: Int): Int {
        if (dividend == 0) {
            return 0
        }
        if (divisor == 1) {
            return dividend
        }
        if (divisor == -1) {
            return maxDivisorMinusOne(dividend)
        }
        if (dividend == divisor) {
            return 1
        }
        val isNegative = dividend > 0 && divisor < 0 || dividend < 0 && divisor > 0

        val resultedDiv = abs(dividend.toLong())
        val delta = abs(divisor.toLong())
        if (resultedDiv < delta) {
            return 0
        }

        var result = 0

        var target = resultedDiv
        while (target >= delta) {
            var current = delta
            var deltaResult = 1
            while (current shl 1 <= target) {
                current = current shl 1
                deltaResult = deltaResult shl 1
            }
            target -= current
            result += deltaResult
        }
        return if (isNegative) {
            -result
        } else {
            result
        }
    }

    private fun maxDivisorMinusOne(dividend: Int): Int {
        if (dividend == Int.MIN_VALUE) {
            return Int.MAX_VALUE
        }
        return -dividend
    }
}


fun main() {
    val s = DivideTwoInts()
    check(7, s.divide(49, 7))
    check(-7, s.divide(-49, 7))
    check(-7, s.divide(-50, 7))
    check(-6, s.divide(-48, 7))

    check(0, s.divide(-6, 7))
    check(Int.MAX_VALUE, s.divide(Int.MIN_VALUE, -1))
    check(Int.MIN_VALUE + 1, s.divide(Int.MAX_VALUE, -1))

    check(0, s.divide(1, 7))
    check(
        0, s.divide(
            -1010369383,
            -2147483648
        )
    )

}

fun check(expected: Int, result: Int) {
    if (expected != result) {
        throw IllegalStateException("incorrect result for $expected, $result")
    }
}