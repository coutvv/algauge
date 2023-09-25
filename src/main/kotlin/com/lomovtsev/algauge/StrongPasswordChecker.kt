package com.lomovtsev.algauge

/**
 * https://leetcode.com/problems/strong-password-checker/
 */
class StrongPasswordChecker {
    fun strongPasswordChecker(password: String): Int {
        if (checkSizeRule(password) && checkSymbolRule(password) && noRowCharacterRule(password)) {
            return 0
        }
        return PassCheck().countChanges(password)
    }

    data class PassCheck(
        var hasUpperLetter: Boolean = false,
        var hasLowLetter: Boolean = false,
        var hasDigit: Boolean = false,
        var lettersToReplace: Int = 0, // could be reduced be letterToAdd (easy!) and lettersToRemove
        var lettersToAdd: Int = 0,
        var lettersToRemove: Int = 0,
        var specialSymbols: Int = 0
    ) {
        fun countChanges(password: String): Int {
            var rowCount = 1
            var currentRowChar: Char = password[0]
            updateSymbolStatus(currentRowChar)
            for (i in 1..<password.length) {
                updateSymbolStatus(password[i])
                if (password[i] == currentRowChar) {
                    rowCount++
                } else {
                    lettersToReplace += rowCount / 3
                    currentRowChar = password[i]
                    rowCount = 1
                }
            }
            lettersToReplace += rowCount / 3
            if (password.length < 6) {
                lettersToAdd = 6 - password.length
            } else if (password.length > 20) {
                lettersToRemove = password.length - 20
            }
            return countResult()
        }

        private fun countResult(): Int {
            var letters = 3
            if (hasUpperLetter) {
                letters--
            }
            if (hasLowLetter) {
                letters--
            }
            if (hasDigit) {
                letters--
            }
            val additional = if (letters < lettersToAdd + lettersToReplace) {
                0
            } else {
                letters - lettersToReplace - lettersToAdd
            }
            return lettersToRemove + lettersToAdd + lettersToReplace + additional
        }

        private fun updateSymbolStatus(symbol: Char) {
            hasUpperLetter = hasUpperLetter || symbol in 'A'..'Z'
            hasLowLetter = hasLowLetter || symbol in 'a'..'z'
            hasDigit = hasDigit || symbol in '0'..'9'
            if (symbol == '!' || symbol == '.') {
                specialSymbols++
            }
        }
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