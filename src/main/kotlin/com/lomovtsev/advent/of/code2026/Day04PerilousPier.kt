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

/**
 * AoC 2026, day 4: Perilous Pier.
 *
 * Для каждого штрихкода нужен минимальный период p, такой что в каждом классе
 * вычетов по модулю p все известные цвета одинаковы ('?' подходит под любой).
 *
 * Период p ПЛОХОЙ  <=>  p делит какую-то разность d = j - i,
 * где s[i] и s[j] известны и различны.
 *
 *  1. Находим все "плохие" d одной свёрткой (NTT): O(n log n).
 *  2. Для каждого p проверяем только кратные p (гармонический ряд): O(n log n).
 */
class NeuroSlop{

    fun solve(lines: List<String>): Int = lines.sumOf { count(it.trim()) }

    fun count(barcode: String): Int {
        val n = barcode.length
        if (n == 0) return 0

        val colors = barcode.filter { it != '?' }.toSet()
        if (colors.size <= 1) return 1

        val bad = badDiffs(barcode, colors)
        for (p in colors.size..n) { // период не может быть меньше числа различных цветов
            var m = p
            while (m < n && !bad[m]) m += p
            if (m >= n) return p
        }
        return n
    }

    /**
     * bad[d] == true  <=>  существует i, что s[i] и s[i + d] известны и различны.
     *
     * conflicts[d] = Σ known[i]·known[i+d]  -  Σ_a ind_a[i]·ind_a[i+d]
     *   (пары с двумя известными цветами минус пары с одинаковым цветом).
     *
     * Автокорреляция x равна свёртке x с reverse(x), элемент n-1+d.
     * Всё линейно, поэтому считаем один раз в частотной области и делаем ОДНО обратное NTT.
     * Значения не превышают n < MOD, так что ненулевой остаток <=> положительное число.
     */
    private fun badDiffs(s: String, colors: Set<Char>): BooleanArray {
        val n = s.length
        var size = 1
        while (size < 2 * n) size = size shl 1

        val knownF = LongArray(size)
        val knownRevF = LongArray(size)
        val sameSum = LongArray(size)

        for (color in colors) {
            val x = LongArray(size)
            val xr = LongArray(size)
            for (i in 0 until n) {
                if (s[i] == color) {
                    x[i] = 1
                    xr[n - 1 - i] = 1
                }
            }
            ntt(x, invert = false)
            ntt(xr, invert = false)
            for (k in 0 until size) {
                knownF[k] = (knownF[k] + x[k]) % MOD
                knownRevF[k] = (knownRevF[k] + xr[k]) % MOD
                sameSum[k] = (sameSum[k] + x[k] * xr[k]) % MOD
            }
        }

        val prod = LongArray(size) { k ->
            ((knownF[k] * knownRevF[k] - sameSum[k]) % MOD + MOD) % MOD
        }
        ntt(prod, invert = true)

        val bad = BooleanArray(n)
        for (d in 1 until n) {
            bad[d] = prod[n - 1 + d] != 0L
        }
        return bad
    }

    private fun ntt(a: LongArray, invert: Boolean) {
        val n = a.size

        // bit-reversal permutation
        var j = 0
        for (i in 1 until n) {
            var bit = n shr 1
            while ((j and bit) != 0) {
                j = j xor bit
                bit = bit shr 1
            }
            j = j xor bit
            if (i < j) {
                val t = a[i]; a[i] = a[j]; a[j] = t
            }
        }

        var len = 2
        while (len <= n) {
            var w = power(ROOT, (MOD - 1) / len)
            if (invert) w = power(w, MOD - 2)
            val half = len shr 1
            var i = 0
            while (i < n) {
                var cur = 1L
                for (k in 0 until half) {
                    val u = a[i + k]
                    val v = a[i + k + half] * cur % MOD
                    a[i + k] = if (u + v >= MOD) u + v - MOD else u + v
                    a[i + k + half] = if (u - v < 0) u - v + MOD else u - v
                    cur = cur * w % MOD
                }
                i += len
            }
            len = len shl 1
        }

        if (invert) {
            val nInv = power(n.toLong(), MOD - 2)
            for (i in a.indices) a[i] = a[i] * nInv % MOD
        }
    }

    private fun power(base: Long, exp: Long): Long {
        var result = 1L
        var b = base % MOD
        var e = exp
        while (e > 0) {
            if (e and 1L == 1L) result = result * b % MOD
            b = b * b % MOD
            e = e shr 1
        }
        return result
    }

    private companion object {
        const val MOD = 998_244_353L
        const val ROOT = 3L
    }
}
