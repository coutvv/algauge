package com.lomovtsev.algauge

/**
 * Easy
 * https://leetcode.com/problems/strong-password-checker-ii/
 */
class StrongPasswordChecker2 {
    fun strongPasswordCheckerII(password: String): Boolean {
        var lCase = false
        var uCase = false
        var digit = false
        var spec = false
        for (i in password.indices) {
            val char = password[i]
            lCase = lCase || char.isLowerCase()
            uCase = uCase || char.isUpperCase()
            digit = digit || char.isDigit()
            spec = spec || specSymbol.contains(char)
            if (i > 0 && password[i] == password[i - 1]) {
                return false
            }
        }
        return lCase && uCase && digit && spec && password.length >= 8
    }

    val specSymbol = "!@#\$%^&*()-+".toCharArray().toSet()
}