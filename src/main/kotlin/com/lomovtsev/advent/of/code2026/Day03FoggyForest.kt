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

    private fun checkSquareOnInterval(x1: Int, y1: Int, x2: Int, y2: Int): Boolean {
        val delta = x2 - x1
        return y1 + delta < size && matrix[x1][y1 + delta] && matrix[x2][y2 + delta]
    }

    private fun findDownDelta(x: Int, y: Int, curDelta: Int): Int {
        var nextCandidate = x + curDelta + 1
        while (nextCandidate < size) {
            if (matrix[nextCandidate][y]) {
                return nextCandidate - x
            }
            nextCandidate++
        }

        return -1;
    }

    /**
     * part 02
     */
    fun resolveSkew(): Int {
        val simpleSquares = resolve()
        var result = 0;
        for (i in 0 until size) {
            val row = matrix[i]
            for (j in 0 until size) {
                // get a point
                if (row[j]) {
                    val skewPoints = findSkewPoints(i, j)
                    for (skewPoint in skewPoints) {
                        if (checkSkewSquare(i, j, skewPoint)) {
                            result++
                        }
                    }
                }
            }
        }
        return result + simpleSquares
    }

    fun findSkewPoints(x: Int, y: Int): List<Point> {
        val result = mutableListOf<Point>()
        for (i in x + 1 until size) {
            for (j in 0 until y) {
                if (matrix[i][j]) {
                    result.add(Point(i, j))
                }
            }
        }
        return result
    }

    /**
     * skew point is lower and lefter
     */
    private fun checkSkewSquare(x1: Int, y1: Int, skewPoint: Point): Boolean {
        val l = skewPoint.x - x1
        val m = y1 - skewPoint.y
        val cx = x1 + m
        val cy = y1 + l
        val dx = skewPoint.x + m
        val dy = skewPoint.y + l
        return cx < size && cy < size && dx < size && dy < size
                && matrix[dx][dy] && matrix[cx][cy]
    }

}

val ZERO = Point(0, 0)
data class Point(val x: Int, val y: Int) {
    fun delta(p: Point): Point {
        return Point(x - p.x, y - p.y)
    }

    operator fun plus(p: Point): Point = Point(x + p.x, y + p.y)

    operator fun minus(p: Point): Point = Point(x - p.x, y - p.y)

    operator fun times(k: Int) = Point(x * k, y * k)
    operator fun div(k: Int) = Point(x / k, y / k)

    operator fun unaryMinus(): Point = Point(-x, -y)
    
    override fun toString(): String {
        return "($x, $y)"
    }
    
    fun aroundStraight(): List<Point> {
        val down = this + Point(1, 0)
        val up = this + Point(-1, 0)
        val left = this + Point(0, -1)
        val right = this + Point(0, +1)
        return listOf(down, up, left, right)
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
