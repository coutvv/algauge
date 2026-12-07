package com.lomovtsev.advent.of.code2026

class Day06ObscuredAirfield {

    fun gridMiddle(input: String): Int {
        val grid = parseGrid(input)
        val restoredMatrix = grid.crawlByMarked()

        println("<<<restored>>>")
        show(restoredMatrix)
        val n = restoredMatrix.size
        val m = restoredMatrix[0].size
        return restoredMatrix[n / 2][m / 2]
    }

    fun findCoordination(input: String, known: Map<Int, Point>, target: Int): Point {
        val grid = parseGrid(input)
        val restoredMatrix = grid.crawlByMarked()
        val matrixPoints = mutableMapOf<Int, Point>()
        for (i in restoredMatrix.indices) {
            for (j in restoredMatrix[0].indices) {
                val lightId = restoredMatrix[i][j]
                if (known.containsKey(lightId)) {
                    matrixPoints[lightId] = Point(i, j)
                }
                if (lightId == target) {
                    matrixPoints[lightId] = Point(i, j)
                }
            }
        }
        val indexedDeltas = calcDeltas(matrixPoints)
        showDelta(indexedDeltas)
        println("------------------------------------------------------------------")
        val realDeltas = calcDeltas(known)
        showDelta(indexedDeltas)
        
        val usedIds = mutableSetOf<Int>()
        val rdKeys = mutableListOf<Point>() // keys to real vectors
        realDeltas.keys.forEach { ab -> 
            if (!usedIds.contains(ab.x) || !usedIds.contains(ab.y)) {
                rdKeys.add(ab)
                usedIds.add(ab.x)
                usedIds.add(ab.y)
            }
        }
        val daKey = rdKeys[0]
        val da = realDeltas[daKey]!!
        val ij1 = indexedDeltas[daKey]!!
        val dbKey = rdKeys[1]
        val db = realDeltas[dbKey]!!
        val ij2 = indexedDeltas[dbKey]!!
        
        val dxdy = findChunkRealDelta(
            da, ij1.x, ij1.y,
            db, ij2.x, ij2.y,
        )
        val dx = dxdy.first
        val dy = dxdy.second
        
        val referencePointId = known.keys.first()
        val referencePoint = known[referencePointId]!!
        val indexedDeltaToTarget = indexedDeltas[Point(referencePointId, target)]!!
        
        return findTargetRealCoordinate(referencePoint, indexedDeltaToTarget, dx, dy)
    }
    
    private fun findTargetRealCoordinate(
        referencePoint: Point,
        indexedDeltaToTarget: Point,
        dx: Point,
        dy: Point,
    ): Point {
        val result = referencePoint + dx * indexedDeltaToTarget.x + dy * indexedDeltaToTarget.y 
        return result
    }

    /**
     * @return - dx, dy of real grid
     */
    private fun findChunkRealDelta(
        da: Point, i1: Int, j1: Int,
        db: Point, i2: Int, j2: Int
    ): Pair<Point, Point>{
        val dy = (db -  da * i2 / i1) / (j2 - j1 * i2 / i1)
        val dx = (da - dy * j1) / i1
        return Pair(dx, dy)
    }

    private fun calcDeltas(points: Map<Int, Point>): Map<Point, Point> {
        val result = mutableMapOf<Point, Point>()
        for (i in points.keys) {
            val a = points[i]!!
            for (j in points.keys) {
                val b = points[j]!!
                if (a != b) {
                    val trans = Point(i, j)
                    result[trans] = b.delta(a)
                }
            }
        }
        return result
    }

    private fun showDelta(deltas: Map<Point, Point>) {
        deltas.forEach { trans, delta ->
            println("${trans.x} -> ${trans.y} : $delta")
        }
    }

    private fun parseGrid(input: String): Grid {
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
    fun crawlByMarked(): Array<IntArray> {
        val anyAnglePoint = angles.first()
        var curPoint = grid[anyAnglePoint]!!

        val lineCache = mutableListOf(anyAnglePoint)

        var restoredMatrix: Array<IntArray> = Array(angles.size) { IntArray(angles.size) } // temporary value
        val marked = mutableSetOf<Int>()
        var cols = -1
        var rows: Int = -1
        var i = 1
        while (i < grid.size) {
            if (cols != -1 && i % cols == 0) {
                println(lineCache)
                val rowNumber = i / cols - 1
                for (j in 0 until cols) {
                    val index = if (rowNumber % 2 == 0) {
                        j
                    } else {
                        cols - j - 1
                    }
                    restoredMatrix[rowNumber][j] = lineCache[index]
                }
                // restore line in matrix
                lineCache.clear()
            }
            val prev = curPoint
            curPoint = curPoint.nextPoint(marked)
            lineCache.add(curPoint.n)
            marked.add(prev.n)
            if (curPoint.isAngle() && cols == -1) {
                cols = i + 1
                rows = grid.size / cols
                restoredMatrix = Array(rows) { IntArray(cols) }
            }
            i++
        }
        // last line is always not even row 
        for (k in 0 until lineCache.size) {
            restoredMatrix[rows - 1][k] = lineCache[k]
        }
        return restoredMatrix
    }
}

data class WiredPoint(
    val n: Int,
    val next: MutableMap<Int, WiredPoint> = mutableMapOf(),
) {
    fun isAngle(): Boolean = next.size == 2

    fun markIfAngle(candidates: MutableSet<Int>) {
        if (isAngle()) {
            candidates.add(n)
        } else {
            candidates.remove(n)
        }
    }

    fun nextPoint(marked: Set<Int>): WiredPoint { // current is not marked
        val variants = next.values.filter {
            !marked.contains(it.n)
        }
        if (variants.size == 1) {
            return variants.first()
        }
        // find with marked neighbor
        val neighbours = variants.filter { it.next.keys.any { pValue -> marked.contains(pValue) } }
        if (neighbours.size == 1) {
            return neighbours.first()
        } else if (neighbours.size > 1) {
            throw error("we have problem")
        } else {
            // find edge point
            return variants.minBy { it.next.size }
        }
    }

}

fun show(matrix: Array<IntArray>) {
    println("MATRIX (${matrix.size}x${matrix[0].size}):")
    for (i in matrix[0].indices) {
        print("---")
    }
    println()
    for (i in matrix.indices) {
        for (j in matrix[0].indices) {
            print(matrix[i][j])
            print("\t")
        }
        println()
    }
    repeat(matrix[0].indices.count()) {
        print("---")
    }
    println()
}
