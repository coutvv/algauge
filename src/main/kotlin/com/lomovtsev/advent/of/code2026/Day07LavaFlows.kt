package com.lomovtsev.advent.of.code2026

class Day07LavaFlows {

    fun findShovel(input: String): Point {
        val instructions = parse(input)
        return instructions.findLocation("SHOVEL")
    }

    private fun parse(input: String): LocationInstructions {
        val locations = mutableMapOf<String, Point>()
        val betweens = mutableMapOf<String, Between>()
        val froms = mutableMapOf<String, From>()
        input.lines().filter { it.isNotBlank() }.forEach { line ->
            if (line.contains(" is at ")) {
                val parts = line.split(" is at ")
                val xy = parts[1].split(",").map { it.toInt() }
                locations[parts[0]] = Point(xy[0], xy[1])
            } else if (line.contains("from")) {
                val parts = line.split(" is ")
                val name = parts[0]
                val relativeRule = parts[1].split(" from ")
                val relativeLocation  = relativeRule[1]
                val dxdy = relativeRule[0].split(",").map { it.toInt() }
                froms[name] = From(relativeLocation, Point(dxdy[0], dxdy[1]))
            } else if (line.contains("is between")) {
                val parts = line.split(" is between ")
                val name = parts[0]
                val bLocs = parts[1].split(" and ")
                betweens[name] = Between(bLocs[0], bLocs[1])
            } else {
                throw IllegalArgumentException("Unexpected line $line")
            }
        }
        return LocationInstructions(
            locations, betweens, froms
        )
    }
}

data class LocationInstructions(
    private val locations: MutableMap<String, Point>,
    private val betweens: Map<String, Between>,
    private val froms: Map<String, From>
) {
    
    fun findLocation(name: String): Point {
        if (locations.containsKey(name)) {
            return locations[name]!!
        }
        if (betweens.containsKey(name)) { // find
            val between = betweens[name]!!
            val pointA = findLocation(between.a)
            val pointB = findLocation(between.b)
            val delta = (pointB - pointA) / 2
            val bPoint = pointA + delta
            locations[name] = pointB
            return bPoint
        }
        if (froms.containsKey(name)) {
            val from = froms[name]!!
            val locationPoint = findLocation(from.location)
            val fromPoint = locationPoint + from.delta
            locations[name] = fromPoint
            return fromPoint
        }
        throw IllegalArgumentException("Location $name not exist")
    }
}

class Between(
    val a: String,
    val b: String,
)

class From(
    val location: String,
    val delta: Point
)
