package com.lomovtsev.advent.of.code2026

class Day04PerilousPier {

    fun count(barcode: String): Int {
        if (independentChars(barcode).size <= 1) {
            return 1
        }
        var result = 2

        while (result < barcode.length && !isFit(barcode, barcode.take(result))) {
            result++
        }

        return result
    }

    private fun isFit(barcode: String, template: String): Boolean {
        var i = 0
        val tmplChars = template.toCharArray()
        while (i < barcode.length) {
            var end = i + template.length
            if (end > barcode.length) {
                end = barcode.length
            }
            val chunk = barcode.substring(i, end)
            // how to compare <?> ???
            if (!isFitChunk(tmplChars, chunk)) {
                if (!tryFitQuestions(tmplChars, chunk)) { // update template
                    return false
                }
            }
            i += template.length
        }
        println(tmplChars)
        return true
    }

    private fun tryFitQuestions(tmplChars: CharArray, chunk: String): Boolean {
        for (i in chunk.indices) {
            if (chunk[i] == tmplChars[i]) {
                continue
            } else if (chunk[i] == '?') { 
                continue // any template char is accepted
            } else if (tmplChars[i] == '?') {
                tmplChars[i] = chunk[i]
            } else {
                return false
            }
        }
        return true
    }

    private fun isFitChunk(template: CharArray, chunk: String): Boolean {
        for (i in 0 until chunk.length) {
            if (template[i] != chunk[i]) {
                return false
            }
        }
        return true
    }

    private fun independentChars(barcode: String): Set<Char> {
        val result = mutableSetOf<Char>()
        for (c in barcode) {
            if (c != '?') {
                result.add(c)
            }
        }
        return result
    }
}
