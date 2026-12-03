package com.lomovtsev.advent.of.code2026

class Day03FoggyForest(
    val size: Int,
    val matrix: Array<BooleanArray>,
) {
    
    fun resolve(): Int {
        var result = 0
        // find all points in a row - then check the points down
        for (i in 0 until size) {
            val row = matrix[i]
            for (j in 0 until size) {
                // get a point
                if (row[j]) {
                    var downTreeDelta = findDownDelta(i, j, 0)
                    while (downTreeDelta != -1) {
                        if (checkSquareOnInterval(i, j, i + downTreeDelta, j)) {
                            result++
                        }
                        downTreeDelta = findDownDelta(i, j, downTreeDelta)
                    }
                }
            }
        }
        return result
    }
    
    fun checkSquareOnInterval(x1: Int, y1: Int, x2: Int, y2: Int): Boolean {
        val delta = x2 - x1
        return y1 + delta < size && matrix[x1][y1 + delta] && matrix[x2][y2 + delta]
    }

    fun findDownDelta(x: Int, y: Int, curDelta: Int): Int {
        var nextCandidate = x + curDelta + 1
        while (nextCandidate < size) {
            if (matrix[nextCandidate][y]) {
                return nextCandidate - x
            }
            nextCandidate++
        }
        
        return -1;
    }
}

fun convert(map: List<String>): Day03FoggyForest {
    val n = map.size
    val matrix: Array<BooleanArray> = Array(n) { BooleanArray(n) }
    for (i in 0 until n) {
        val row = map[i]
        for (j in 0 until n) {
            if (row[j] == '#') {
                matrix[i][j] = true
            }
        }
    }
    return Day03FoggyForest(n, matrix)
}
