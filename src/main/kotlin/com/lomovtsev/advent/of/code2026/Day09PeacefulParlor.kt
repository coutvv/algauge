package com.lomovtsev.advent.of.code2026

class Day09PeacefulParlor {


}

fun parseBoard(input: String): Board {
    val chars = input.split("\n").map { it.toCharArray() }
    val matrix = Array(chars.size) { Array<Trace>(chars.size) { NULL } }
    for (i in chars.indices) {
        for (j in chars[0].indices) {
            matrix[i][j] = chars[i][j].toTrace(i, j, matrix)
        }
    }
    return Board(matrix)
}

class Board(
    val matrix: Array<Array<Trace>>,
    val n: Int = matrix.size
) {
    override fun toString(): String {
        return matrix.joinToString("\n") { row ->
            row.joinToString("") { trace -> trace.toString() }
        }
    }

    fun fixPartly() {
        var lastChanges = 0
        do {
            lastChanges = 0
            for (i in 0 until n) {
                for (j in 0 until n) {
                    val trace = matrix[i][j]
                    if (trace is Damaged) {
                        val fixedTrace = trace.fitTrace()
                        if (fixedTrace != null && fixedTrace != trace) {
                            lastChanges++
                            matrix[i][j] = fixedTrace
                        }
                    }
                }
            }
        } while( lastChanges > 0)
    }
}

sealed class Trace(val x: Int, val y: Int, val matrix: Array<Array<Trace>>?) {
    open fun up(): Boolean = false
    open fun down(): Boolean = false
    open fun left(): Boolean = false
    open fun right(): Boolean = false

    open fun basePrice(): Int = 0

    override fun toString(): String = "?"

    open fun fitTrace(): Trace? = null

    fun isLeftConnected(): Boolean {
        if (y == 0) return false
        return matrix!![x][y-1].right()
    }

    fun isRightConnected(): Boolean {
        if (y == matrix!!.size - 1) return false
        return matrix[x][y+1].left()
    }

    fun isUpConnected(): Boolean {
        if (x == 0) return false
        return matrix!![x-1][y].down()
    }

    fun isDownConnected(): Boolean {
        if (x == matrix!!.size - 1) return false
        return matrix[x+1][y].up()
    }
}


class Obstruction(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun toString(): String = "#"
}

val NULL = Damaged(-1, -1, null)

class Damaged(x: Int, y: Int, matrix: Array<Array<Trace>>?) : Trace(x, y, matrix) {
    override fun up(): Boolean = true
    override fun down(): Boolean = true
    override fun left(): Boolean = true
    override fun right(): Boolean = true
    override fun toString(): String = "."

    override fun fitTrace(): Trace? {
        var counter = 0
        if (isLeftConnected()) counter++
        if (isRightConnected()) counter++
        if (isUpConnected()) counter++
        if (isDownConnected()) counter++
        if (counter < 2) {
            println("there is fucking errors")
            return null
        }
        if (counter != 2) {
            return this
        }
        if (isUpConnected() && isDownConnected()) {
            return TraceV(x, y, matrix!!)
        }
        if (isLeftConnected() && isRightConnected()) {
            return TraceH(x, y, matrix!!)
        }
        if (isUpConnected() && isLeftConnected()) {
            return TraceJ(x, y, matrix!!)
        }
        if (isUpConnected() && isRightConnected()) {
            return TraceL(x, y, matrix!!)
        }
        if (isDownConnected() && isLeftConnected()) {
            return Trace7(x, y, matrix!!)
        }
        if (isDownConnected() && isRightConnected()) {
            return TraceF(x, y, matrix!!)
        }
        throw IllegalArgumentException("Invalid trace")
    }
}

class TraceV(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun up(): Boolean = true
    override fun down(): Boolean = true
    override fun basePrice(): Int = 2
    override fun toString(): String = "|"
}

class TraceH(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun left(): Boolean = true
    override fun right(): Boolean = true
    override fun basePrice(): Int = 3
    override fun toString(): String = "-"
}

class TraceF(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun down(): Boolean = true
    override fun right(): Boolean = true
    override fun basePrice(): Int = 5
    override fun toString(): String = "F"
}

class Trace7(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun left(): Boolean = true
    override fun down(): Boolean = true
    override fun basePrice(): Int = 7
    override fun toString(): String = "7"
}

class TraceL(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun up(): Boolean = true
    override fun right(): Boolean = true
    override fun basePrice(): Int = 11
    override fun toString(): String = "L"
}

class TraceJ(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun up(): Boolean = true
    override fun left(): Boolean = true
    override fun basePrice(): Int = 13
    override fun toString(): String = "J"
}

fun Char.toTrace(x: Int, y: Int, matrix: Array<Array<Trace>>): Trace {
    return when (this) {
        '#' -> Obstruction(x, y, matrix)
        '.' -> Damaged(x, y, matrix)
        '|' -> TraceV(x, y, matrix)
        '-' -> TraceH(x, y, matrix)
        'F' -> TraceF(x, y, matrix)
        '7' -> Trace7(x, y, matrix)
        'L' -> TraceL(x, y, matrix)
        'J' -> TraceJ(x, y, matrix)
        else -> throw IllegalArgumentException("Invalid character $this")
    }
}
