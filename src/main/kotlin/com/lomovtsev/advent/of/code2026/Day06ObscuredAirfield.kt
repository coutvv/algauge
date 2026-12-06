package com.lomovtsev.advent.of.code2026

class Day06ObscuredAirfield {

    fun mid(input: String): Int {
        return parseGrid(input).findByBanning()
    }

    fun parseGrid(input: String): Grid {
        val result = HashMap<Int, WiredPoint>()
        val wires = input.split("\n")
        val angles = mutableSetOf<Int>()
        wires.forEach { it ->
            val points = it.split("-")
            val start = points[0].toInt()
            val ends = points[1].split(",").map { e -> e.toInt() }
            val startPoint = result.computeIfAbsent(start) { WiredPoint(start) }
            ends.forEach { end ->
                val endPoint = result.computeIfAbsent(end) { WiredPoint(end) }
                startPoint.next[end] = endPoint
                endPoint.next[start] = startPoint
                endPoint.markIfAngle(angles)
            }
            startPoint.markIfAngle(angles)
        }
        return Grid(result, angles)
    }
}

data class Grid(
    private val grid: Map<Int, WiredPoint>,
    private val angles: Set<Int>
) {
    fun crawlByMarked(): Int {
        return 0
    }
    
    fun findByBanning(): Int {
        val anyAnglePoint = angles.first()
        var curPoint = grid[anyAnglePoint]!!
        var size = 1
        var rows = -1
        var cols = -1
        var counter = 0
        var isRowWalking = true
        var rowBackward = false
        var colBackward = false
        var n: Int // size!
        var m: Int
        var restoredMatrix: Array<IntArray>
        val banned = mutableMapOf(anyAnglePoint to size)
        val lineCache = mutableListOf(curPoint.n)
        while (size < grid.size) {
            counter++
            if ((angles.contains(curPoint.n) && size != 1) || (isRowWalking && counter == rows) || (!isRowWalking && counter == cols)) {
                if (rows == -1) {
                    n = counter
                    m = grid.size / n
                    restoredMatrix = Array(n) { IntArray(m) { 0 } }
                }
                if (isRowWalking) { // switch to cols
                    isRowWalking = false
                    rows = counter - 1
                    rowBackward = !rowBackward
                } else { // switch to rows
                    isRowWalking = true
                    cols = counter - 1
                    colBackward = !colBackward
                }
                
                counter = 0
                print(lineCache.toString())
                println()
                // TODO: fill cache
                lineCache.clear()
            }
            curPoint = curPoint.nextEdge(banned)
            lineCache.add(curPoint.n)
            banned[curPoint.n] = size
            size++
        }
        // last cache
        print(lineCache.toString())
        println()
        val answer = lineCache[lineCache.size / 2]
        return answer
        // TODO: fill cache
//        return curPoint.n // last element by snake walking! not middle
    }
    
    fun fill(
        restoredMatrix: Array<IntArray>, 
        lineCache: List<Int>, 
        isRowWalking: Boolean, rowBackward: Boolean, colBackward: Boolean
    ) {
        
    }
}

data class WiredPoint(
    val n: Int,
    val next: MutableMap<Int, WiredPoint> = mutableMapOf(),
) {
    fun isEdge(): Boolean = next.size == 3 || next.size == 2
    fun isAngle(): Boolean = next.size == 2

    fun markIfAngle(candidates: MutableSet<Int>) {
        if (isAngle()) {
            candidates.add(n)
        } else {
            candidates.remove(n)
        }
    }

    fun nextEdge(banned: Map<Int, Int>): WiredPoint {
        val variants = next.values.filter {
            !banned.contains(it.n)
        }
        val edged = variants.firstOrNull { it.isEdge() }
        if (edged != null) {
            return edged
        }

        return variants.minWith(
            compareBy( { it.bannedRating(banned) })
        )
    }

    private fun freeConnections(banned: Map<Int, Int>): Int {
        return next.values.filter { !banned.contains(it.n) }.size
    }

    private fun bannedRating(banned: Map<Int, Int>): Int {
        return next.values.filter { banned.contains(it.n) }.minOfOrNull { banned[it.n]!! }!!
    }
}
