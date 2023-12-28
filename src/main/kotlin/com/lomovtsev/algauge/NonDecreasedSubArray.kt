package com.lomovtsev.algauge

import kotlin.math.min

/**
 * Solution with Dynamic Programming
 *
 * https://leetcode.com/problems/find-maximum-non-decreasing-array-length/
 */
class Solution {
    fun findMaximumLength(nums: IntArray): Int {

        val trices = mutableListOf(Trice(0,0,0))

        var pre = 0
        var res = 0
        var j = 0

        for (i in 0..<nums.size) {
            pre += nums[i]
            j = min(j, trices.size - 1)

            while ((j+1) < trices.size && pre >= trices[j+1].lastPlusPre) {
                j++
            }

            val curDp = trices[j].dp
            res = curDp

            val last = pre - trices[j].pre.toLong()

            while (trices.isNotEmpty() && trices.last().lastPlusPre >= last + pre) {
                trices.removeLast()
            }
            trices.add(Trice(last+pre, pre, curDp))

        }

        return res
    }
}

data class Trice(
    val lastPlusPre: Long,
    val pre: Int,
    val dp: Int
)

fun main() {

    test(listOf(3), 1)
    test(listOf(3, 3, 3, 3), 4)
    test(listOf(3, 3, 4, 3), 3)
    test(listOf(4, 3, 2, 2, 6), 3)
    test(listOf(1, 1, 1, 1, 4, 1, 5, 5, 5, 10), 9) // hard cases
    test(listOf(1, 1, 1, 1, 3, 1, 1, 5, 6, 10), 8)
}

fun test(ints: List<Int>, expect: Int) {
    val result = Solution().findMaximumLength(ints.toIntArray())
    assert(result == expect) {
        println("killed $ints, expected $expect, real: $result")
    }
}