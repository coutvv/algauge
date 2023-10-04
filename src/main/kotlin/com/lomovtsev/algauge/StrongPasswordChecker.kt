package com.lomovtsev.algauge

import kotlin.math.max
import kotlin.math.min

/**
 * https://leetcode.com/problems/strong-password-checker/
 */
class StrongPasswordChecker {
    fun strongPasswordChecker(password: String): Int {
        return PassCheck(password).countChanges()
    }

    data class PassCheck(
        val password: String,
        var hasUpperLetter: Boolean = false,
        var hasLowLetter: Boolean = false,
        var hasDigit: Boolean = false,
        var lettersToReplace: Int = 0, // could be reduced be letterToAdd (easy!) and lettersToRemove
        var lettersToAdd: Int = 0,
        var lettersToRemove: Int = 0,
        var specialSymbols: Int = 0
    ) {


        fun countChanges(): Int {
            var result = 0

            val arr = checkSymRuleAndCountRow()

            val symRuleMissing = countSymRule()
            val size = password.length

            if (size < 6) {
                lettersToAdd = max(0, 6 - (size + symRuleMissing))
                result += symRuleMissing + max(0, 6 - (size + symRuleMissing))
            } else {
                lettersToRemove = max(arr.size - 20, 0)
                var overLen = max(arr.size - 20, 0)
                result += overLen

                if (overLen > 0) {
                    for (k in 1..2) {
                        for (i in arr.indices) {
                            if (arr[i] < 3 || arr[i] % 3 != (k - 1)) {
                                // continue
                            } else {
                                arr[i] -= min(overLen, k)
                                overLen -= k
                            }
                        }
                    }
                }

                var leftOver = 0
                for (i in arr.indices) {
                    if (arr[i] >= 3 && overLen > 0) {
                        val need = arr[i] - 2
                        arr[i] -= overLen
                        overLen -= need
                    }
                    if (arr[i] >= 3) {
                        leftOver += arr[i] / 3
                    }
                }
                result += max(symRuleMissing, leftOver)
            }

            return result
        }

        private fun checkSymRuleAndCountRow(): IntArray {
            val arr = IntArray(password.length)
            var i = 0
            while (i < arr.size) {
                updateSymbolStatus(password[i])
                val j = i
                while (i < password.length && password[i] == password[j]) {
                    i++
                }
                arr[j] = i - j
            }
            return arr
        }

        private fun countSymRule(): Int {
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
            return letters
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

}