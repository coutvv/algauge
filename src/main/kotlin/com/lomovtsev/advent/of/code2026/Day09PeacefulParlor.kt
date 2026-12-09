package com.lomovtsev.advent.of.code2026

class Day09PeacefulParlor {


}

fun parseBoard(input: String): Board {
    val chars = input.split("\n").map { it.toCharArray() }
    val matrix = Array(chars.size){Array<Trace>(chars.size){ Damaged(-1, -1) } }
    for (i in chars.indices) {
        for (j in chars[0].indices) {
            matrix[i][j] = chars[i][j].toTrace(i, j)
        }
    }
    return Board(matrix)
}

class Board(
    val matrix: Array<Array<Trace>>,
) {
    override fun toString(): String {
        return matrix.joinToString("\n") { row -> 
            row.joinToString("") { trace -> trace.toString() } 
        }
    }
}

sealed class Trace(val x: Int, val y: Int) {
    open fun up(): Boolean = false
    open fun down(): Boolean = false
    open fun left(): Boolean = false
    open fun right(): Boolean = false
    override fun toString(): String = "?"
}

class Obstruction(x: Int, y: Int) : Trace(x, y) {
    override fun toString(): String = "#"
}
class Damaged(x: Int, y: Int) : Trace(x, y) {
    override fun up(): Boolean = true
    override fun down(): Boolean = true
    override fun left(): Boolean = true
    override fun right(): Boolean = true
    override fun toString(): String = "."
}

class TraceV(x: Int, y: Int) : Trace(x, y) {
    override fun up(): Boolean = true
    override fun down(): Boolean = true
    override fun toString(): String = "|"
}
class TraceH(x: Int, y: Int) : Trace(x, y) {
    override fun left(): Boolean = true
    override fun right(): Boolean = true
    override fun toString(): String = "-"
}
class TraceF(x: Int, y: Int) : Trace(x, y) {
    override fun down(): Boolean = true
    override fun right(): Boolean = true
    override fun toString(): String = "F"
}
class Trace7(x: Int, y: Int) : Trace(x, y) {
    override fun left(): Boolean = true
    override fun down(): Boolean = true
    override fun toString(): String = "7"
}
class TraceL(x: Int, y: Int) : Trace(x, y) {
    override fun up(): Boolean = true
    override fun right(): Boolean = true
    override fun toString(): String = "L"
}
class TraceJ(x: Int, y: Int) : Trace(x, y) {
    override fun up(): Boolean = true
    override fun left(): Boolean = true
    override fun toString(): String = "J"
}

fun Char.toTrace(x: Int, y: Int): Trace {
    return when (this) {
        '#' -> Obstruction(x, y)
        '.' -> Damaged(x, y)
        '|' -> TraceV(x, y)
        '-' -> TraceH(x, y)
        'F' -> TraceF(x, y)
        '7' -> Trace7(x, y)
        'L' -> TraceL(x, y)
        'J' -> TraceJ(x, y)
        else -> throw IllegalArgumentException("Invalid character $this")
    }
}
