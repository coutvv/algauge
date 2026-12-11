package com.lomovtsev.advent.of.code2026

fun solveDay10Part01(input: String): Long {
    val parts= parseRegions(input).map { it.sumOf { reg -> reg.minimumSteps() } }
    return parts.mult()
}

fun parseRegions(input: String): List<List<Region>> {
    val separatedFields = input.split("\n\n").map { it.trim() }

    return separatedFields.map { field -> field.toCharGrid().cutOnSeparated().map {Region(it)} }
}

class Region(val grid: GridA<Char>) {
    fun minimumSteps(): Int {
        val startPoint = grid.find('@')
        val endPoint = grid.find('S')

        val absoluteMinimumPathSize = endPoint.x - startPoint.x + endPoint.y - startPoint.y
        val result = makeStep(startPoint, emptyList(), emptySet(), absoluteMinimumPathSize)
        
        return result!!
    }

    private fun makeStep(cur: Point, prev: List<Point>, checked: Set<Point>, absMin: Int): Int? {
        if (grid[cur] == 'S') {
            return checked.size 
        }
        val nextSteps = findNext(cur, checked)
        var minSize: Int? = null
        for (p in nextSteps) {
            val pathSize = makeStep(p, prev + cur, checked + cur, absMin)
            if (pathSize == absMin) {
                minSize = pathSize
                break
            } 
            if (minSize == null || pathSize != null && minSize > pathSize) {
                minSize = pathSize
            }
        }
        return minSize
    }
    
    fun findNext(cur: Point, prev: Set<Point>): List<Point> {
        val nextPoints = cur.aroundStraight()
            .filter { (grid.getOrNull(it) == '.' || grid.getOrNull(it) == 'S') && it !in prev }
        return nextPoints
    }


    override fun toString(): String = grid.toString()
}


class GridA<T>(val height: Int, val width: Int, init: (x: Int, y: Int) -> T) {
    private val cells = MutableList(height * width) { init(it % height, it / height) }

    operator fun get(x: Int, y: Int): T = cells[y * height + x]
    operator fun set(x: Int, y: Int, v: T) {
        cells[y * height + x] = v
    }

    operator fun get(p: Point) = get(p.x, p.y)

    fun getOrNull(p: Point) = getOrNull(p.x, p.y)

    fun getOrNull(x: Int, y: Int): T? =
        if (x in 0 until height && y in 0 until width) get(x, y) else null

    override fun toString() = (0 until width).joinToString("\n") { y ->
        (0 until height).joinToString("") { x -> get(x, y).toString() }
    }

    fun find(target: T): Point {
        for (x in 0 until height) {
            for (y in 0 until width) {
                if (this[x, y] == target) {
                    return Point(x, y)
                }
            }
        }
        throw IllegalStateException("No target found")
    }

    private fun findInnerWallIndexes(): List<Int> {
        val result = mutableListOf<Int>()
        for (j in 1 until width - 1) {
            val r = this[1, j]
            if (r == '#') {
                var isWall = true
                for (i in 1 until height - 1) {
                    if (this[i, j] != '#') {
                        isWall = false
                    }
                }
                if (isWall) {
                    result.add(j)
                }
            }
        }
        return result
    }

    fun cutOnSeparated(): List<GridA<T>> {
        val wallIndexes = findInnerWallIndexes() + (width - 1)
        var prev = 0
        val result = mutableListOf<GridA<T>>()
        for (delta in wallIndexes) {
            val sliceHeight = delta - prev + 1
            val slicedGrid = GridA(height, sliceHeight) { x, y -> get(x, y + prev) }
            result.add(slicedGrid)
            prev = delta
        }
        return result
    }

}

fun String.toCharGrid(): GridA<Char> {
    val lines = lines()
    return GridA(lines.size, lines[0].length) { x, y -> lines[x][y] }
}
