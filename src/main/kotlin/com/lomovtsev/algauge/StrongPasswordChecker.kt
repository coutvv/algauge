package com.lomovtsev.algauge

/**
 * https://leetcode.com/problems/strong-password-checker/
 */
class StrongPasswordChecker {
    fun strongPasswordChecker(password: String): Int {
        if (checkSizeRule(password) && checkSymbolRule(password) && noRowCharacterRule(password)) {
            return 0
        }
        throw IllegalStateException("not implemented yet") // TODO: fix it
    }

    private fun checkSizeRule(password: String): Boolean {
        return password.length in 6..20
    }

    private fun checkSymbolRule(password: String): Boolean {
        var hasUpperLetter = false
        var hasLowLetter = false
        var hasDigit = false
        password.forEach {
            hasUpperLetter = hasUpperLetter || it in 'A'..'Z'
            hasLowLetter = hasLowLetter || it in 'a'..'z'
            hasDigit = hasDigit || it in '0'..'9'
        }
        return hasUpperLetter && hasLowLetter && hasDigit
    }

    private fun noRowCharacterRule(password: String): Boolean {
        var currentCount = 1
        var currentCharacter = password[0]

        for (i in 1..<password.length) {
            if (password[i] == currentCharacter) {
                currentCount++
                if (currentCount == 3) {
                    return false
                }
            } else {
                currentCharacter = password[i]
                currentCount = 1
            }
        }
        return true
    }

}