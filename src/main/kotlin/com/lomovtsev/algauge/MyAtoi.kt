package com.lomovtsev.algauge

/**
 * https://leetcode.com/problems/string-to-integer-atoi/
 */
class MyAtoi {
    val MAX = 2147483648L

    fun myAtoi(s: String): Int {
        var result = 0L
        var sign = 1
        var numStarted = false
        for (i in s.indices) {
            val char = s[i]
            if (numStarted) {
                if (char.isDigit() && result <= MAX) {
                    result *= 10
                    result += char.digitToInt()
                } else {
                    break
                }
            } else {
                if (char == '+' || char == '-') {
                    if (char == '-') {
                        sign = -1
                    }
                    numStarted = true
                } else if (char.isDigit()) {
                    result += char.digitToInt()
                    numStarted = true
                } else if (char != ' ') {
                    return 0
                }
            }
        }
        return if (sign > 0 && result >= Int.MAX_VALUE) {
            Int.MAX_VALUE
        } else if (sign < 0 && result >= MAX) {
            Int.MIN_VALUE
        } else {
            result.toInt() * sign
        }
    }
}

fun main() {
    val solution = MyAtoi()

    myAssert(123, solution.myAtoi("   +123  "))
    myAssert(Int.MAX_VALUE, solution.myAtoi("   +1232147483647  "))
    myAssert(Int.MIN_VALUE, solution.myAtoi("   -1232147483647  "))
    myAssert(111, solution.myAtoi("111"))
    myAssert(0, solution.myAtoi("a123"))
    myAssert(-10, solution.myAtoi("-10"))
    myAssert(0, solution.myAtoi(""))
    myAssert(101, solution.myAtoi("   +000101"))
    myAssert(-101, solution.myAtoi("   -000101"))
}

fun myAssert(expected: Int, real: Int) {
    if (expected != real) {
        println("This is wrong! $expected $real")
    }
}
