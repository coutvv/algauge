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
        var lastChanges: Int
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
        } while (lastChanges > 0)
    }

    fun fixFully() {
        TODO()
    }

    fun calcTime(): Long {
        var result = 0L
        for (i in 0 until n) {
            for (j in 0 until n) {
                val trace = matrix[i][j]
                if (trace is Survivor) {
                    result += trace.positionFactor() * trace.basePrice()
                }
            }
        }
        return result
    }
}

// x - height, y - weight : сверху/вниз слева/направо
sealed class Trace(val x: Int, val y: Int, val matrix: Array<Array<Trace>>?, val n: Int = matrix?.size ?: 0) {
    open fun up(): Boolean = false
    open fun down(): Boolean = false
    open fun left(): Boolean = false
    open fun right(): Boolean = false

    open fun isConnectable(): Boolean = false

    fun getUp(): Trace? {
        if (x == 0) return null
        return matrix!![x - 1][y]
    }

    fun getDown(): Trace? {
        if (x == n - 1) return null
        return matrix!![x + 1][y]
    }

    fun getLeft(): Trace? {
        if (y == 0) return null
        return matrix!![x][y - 1]
    }

    fun getRight(): Trace? {
        if (y == n - 1) return null
        return matrix!![x][y + 1]
    }
    abstract fun getNext(prev: Trace): Trace

    open fun basePrice(): Int = 0
    fun positionFactor(): Int = (1 + x + 1000 * y)

    override fun toString(): String = "?"

    open fun fitTrace(): Trace? = null

    fun isLeftConnected(): Boolean = getLeft()?.right() ?: false
    fun isRightConnected(): Boolean = getRight()?.left() ?: false
    fun isUpConnected(): Boolean = getUp()?.down() ?: false
    fun isDownConnected(): Boolean = getDown()?.up() ?: false
    
    open fun fixVariants(): List<Trace> = emptyList()
}


class Obstruction(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix) {
    override fun getNext(prev: Trace): Trace {
        throw IllegalArgumentException("obstruction has no next")
    }

    override fun toString(): String = "#"
}

val NULL = Damaged(-1, -1, null)

class Damaged(x: Int, y: Int, matrix: Array<Array<Trace>>?) : Trace(x, y, matrix) {
    override fun up(): Boolean = true
    override fun down(): Boolean = true
    override fun left(): Boolean = true
    override fun right(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        throw IllegalArgumentException("Damaged has no next")
    }

    override fun toString(): String = "."

    override fun fixVariants(): List<Trace> {
        val blockedLeft = !isLeftConnected()
        val blockedRight = !isRightConnected()
        val blockedUp = !isUpConnected() 
        val blockedDown = !isDownConnected() 

        val result = mutableListOf<Trace>()
        if (blockedLeft && blockedRight) {
            result.add(TraceV(x, y, matrix!!))
        }
        if (blockedUp && blockedDown) {
            result.add(TraceH(x, y, matrix!!))
        }
        if (blockedDown && blockedRight) {
            result.add(TraceJ(x, y, matrix!!))
        }
        if (blockedDown && blockedLeft) {
            result.add(TraceL(x, y, matrix!!))
        }
        if (blockedUp && blockedRight) {
            result.add(Trace7(x, y, matrix!!))
        }
        if (blockedUp && blockedLeft) {
            result.add(TraceF(x, y, matrix!!))
        }
        return result
    }

    override fun fitTrace(): Trace? {
        val toLeft = isLeftConnected() && getLeft() is Survivor
        val toRight = isRightConnected() && getRight() is Survivor
        val toUp = isUpConnected() && getUp() is Survivor
        val toDown = isDownConnected() && getDown() is Survivor

        val blockedLeft = !isLeftConnected()
        val blockedRight = !isRightConnected()
        val blockedUp = !isUpConnected()
        val blockedDown = !isDownConnected()

        val connectedCounter = listOf(toLeft, toRight, toUp, toDown).count { it }
        val blockedCounter = listOf(blockedLeft, blockedRight, blockedUp, blockedDown).count { it }
        if (blockedCounter != 2 && connectedCounter != 2) {
            return this // still unknown fix
        }
        if (toUp && toDown || blockedLeft && blockedRight) {
            return TraceV(x, y, matrix!!)
        }
        if (toLeft && toRight || blockedUp && blockedDown) {
            return TraceH(x, y, matrix!!)
        }
        if (toUp && toLeft || blockedDown && blockedRight) {
            return TraceJ(x, y, matrix!!)
        }
        if (toUp && toRight || blockedDown && blockedLeft) {
            return TraceL(x, y, matrix!!)
        }
        if (toDown && toLeft || blockedUp && blockedRight) {
            return Trace7(x, y, matrix!!)
        }
        if (toDown && toRight || blockedUp && blockedLeft) {
            return TraceF(x, y, matrix!!)
        }
        throw IllegalArgumentException("Invalid trace")
    }
}

interface Survivor

class TraceV(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix), Survivor {
    override fun up(): Boolean = true
    override fun down(): Boolean = true
    override fun basePrice(): Int = 2
    override fun toString(): String = "|"
    override fun isConnectable(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        return if (prev == getUp()) {
            getDown()!!
        } else {
            getUp()!!
        }
    }
}

class TraceH(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix), Survivor {
    override fun left(): Boolean = true
    override fun right(): Boolean = true
    override fun basePrice(): Int = 3
    override fun toString(): String = "-"
    override fun isConnectable(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        return if (prev == getLeft()) {
            getRight()!!
        } else {
            getLeft()!!
        }
    }
}

class TraceF(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix), Survivor {
    override fun down(): Boolean = true
    override fun right(): Boolean = true
    override fun basePrice(): Int = 5
    override fun toString(): String = "F"
    override fun isConnectable(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        return if (prev == getRight()) {
            getDown()!!
        } else {
            getRight()!!
        }
    }
}

class Trace7(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix), Survivor {
    override fun left(): Boolean = true
    override fun down(): Boolean = true
    override fun basePrice(): Int = 7
    override fun toString(): String = "7"
    override fun isConnectable(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        return if (prev == getLeft()) {
            getDown()!!
        } else {
            getLeft()!!
        }
    }
}

class TraceL(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix), Survivor {
    override fun up(): Boolean = true
    override fun right(): Boolean = true
    override fun basePrice(): Int = 11
    override fun toString(): String = "L"
    override fun isConnectable(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        return if (prev == getUp()) {
            getRight()!!
        } else {
            getUp()!!
        }
    }
}

class TraceJ(x: Int, y: Int, matrix: Array<Array<Trace>>) : Trace(x, y, matrix), Survivor {
    override fun up(): Boolean = true
    override fun left(): Boolean = true
    override fun basePrice(): Int = 13
    override fun toString(): String = "J"
    override fun isConnectable(): Boolean = true
    override fun getNext(prev: Trace): Trace {
        return if (prev == getLeft()) {
            getUp()!!
        } else {
            getLeft()!!
        }
    }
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
