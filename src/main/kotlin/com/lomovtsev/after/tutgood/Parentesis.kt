package com.lomovtsev.after.tutgood

class Parentesis {
    fun isOkay(s: String): Boolean {
        var counter = 0
        for (c in s) {
            if (c == '(') {
                counter++
            } else {
                counter--
            }
            if (counter < 0) {
                return false
            }
        }
        if (counter != 0) {
            return false
        } else {
            return true
        }
    }
}

fun main() {
    check("()()()()", true)
    check("((((()))))", true)
    check(")()(", false)
    check("((((()))", false)
    check("((((())))))))))", false)
}

fun check(s: String, expected: Boolean) {
    if (Parentesis().isOkay(s) != expected) {
        println("what the fuck? " + s)
    } else {
        println("okay... " + s)
    }
}
