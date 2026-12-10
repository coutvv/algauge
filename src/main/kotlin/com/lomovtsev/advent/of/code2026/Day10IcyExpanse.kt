package com.lomovtsev.advent.of.code2026

fun parseRegions(input: String): List<Region> {
    val separatedFields = input.split("\n\n")
    
    return separatedFields.map { field -> field.toCharGrid().cutOnSeparated() }
        .flatten().map { Region(it) }
}

class Region(val grid: GridA<Char>) {
    fun minimumSteps(): Int = TODO("separate all regions and fields")

    override fun toString(): String {
        return grid.toString()
    }
}


class GridA<T>(val width: Int, val height: Int, init: (x: Int, y: Int) -> T) {
    private val cells = MutableList(width * height) { init(it % width, it / width) }

    operator fun get(x: Int, y: Int): T = cells[y * width + x]
    operator fun set(x: Int, y: Int, v: T) { cells[y * width + x] = v }

    fun getOrNull(x: Int, y: Int): T? =
        if (x in 0 until width && y in 0 until height) get(x, y) else null

    override fun toString() = (0 until height).joinToString("\n") { y ->
        (0 until width).joinToString("") { x -> get(x, y).toString() }
    }
    
    private fun findInnerWallIndexes(): List<Int> {
        val result = mutableListOf<Int>()
        for (j in 1 until height - 1) {
            val r = this[1, j]
            if (r == '#') {
                var isWall = true
                for (i in 1 until width - 1) {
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
        val wallIndexes = findInnerWallIndexes() + (height - 1) 
        var prev = 0
        val result = mutableListOf<GridA<T>>()
        for (delta in wallIndexes) {
            val sliceHeight = delta - prev + 1
            val slicedGrid = GridA(width, sliceHeight) { x, y -> get(x, y + prev) }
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
