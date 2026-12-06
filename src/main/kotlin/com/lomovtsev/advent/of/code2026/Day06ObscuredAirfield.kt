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
    fun findByBanning(): Int {
        val anyAnglePoint = angles.first()
        var curPoint = grid[anyAnglePoint]!!
        var size = 1
        var rows = -1
        var cols = -1
        var counter = 0
        var isRowWalking = true
        val banned = mutableMapOf(anyAnglePoint to size)
        while (size < grid.size) {
            counter++
            print("${curPoint.n} ")
            if ((angles.contains(curPoint.n) && size != 1) || (isRowWalking && counter == rows) || (!isRowWalking && counter == cols)) {
                if (isRowWalking) {
                    isRowWalking = false
                    rows = counter - 1
                } else {
                    isRowWalking = true
                    cols = counter - 1
                }
                counter = 0
                println()
            }
            curPoint = curPoint.nextEdge(banned)
            banned[curPoint.n] = size
            size++
        }
        return curPoint.n // last element by snake walking! not middle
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
