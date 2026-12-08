package com.lomovtsev.advent.of.code2026

class Day07LavaFlows {

    fun find(input: String, locationName: String = "SHOVEL"): Point {
        val instructions = parse(input)
        return instructions.findLocation(locationName)
    }

    private fun parse(input: String): LocationInstructions {
        val locations = mutableMapOf<String, Point>()
        val betweens = mutableMapOf<String, Between>()
        val froms = mutableMapOf<String, From>()
        val touchedBw = mutableMapOf<String, List<Between>>()
        val touchedFrom = mutableMapOf<String, List<From>>()
        val filteredFroms = mutableListOf<From>()
        input.lines().filter { it.isNotBlank() }.forEach { line ->
            if (line.contains(" is at ")) {
                val parts = line.split(" is at ")
                val name= parts[0]
                val xy = parts[1].split(",").map { it.toInt() }
                if (locations.containsKey(name)) {
                    println("locs already has $name: ${locations[name]}")
                }
                locations[name] = Point(xy[0], xy[1])
            } else if (line.contains("from")) {
                val parts = line.split(" is ")
                val name = parts[0]
                val relativeRule = parts[1].split(" from ")
                val relativeLocation = relativeRule[1]
                val dxdy = relativeRule[0].split(",").map { it.toInt() }
                val res = From(relativeLocation, Point(dxdy[0], dxdy[1]), name)
                if (froms.containsKey(name)) {
                    // try to add reversed
                    if (froms.containsKey(res.location)) {
                        filteredFroms.add(res)
                        println("from already has $name : ${froms[name]} and reversed ${res.location}: ${froms[res.location]}")
                    } else {
                        froms[res.location] = res.reverse()
                    }
                } else {
                    froms[name] = res
                }
                
                touchedFrom[relativeLocation] = (touchedFrom.getOrDefault(relativeLocation, emptyList()) + res)
            } else if (line.contains("is between")) {
                val parts = line.split(" is between ")
                val name = parts[0]
                if (betweens.containsKey(name)) {
                    println("betweens already has $name: ${betweens[name]}")
                }
                val bLocs = parts[1].split(" and ")
                val locA = bLocs[0]
                val locB = bLocs[1]
                betweens[name] = Between(locA, locB, name)
                touchedBw[locA] = touchedBw.getOrDefault(locA, emptyList()) + betweens[name]!!
                touchedBw[locB] = touchedBw.getOrDefault(locB, emptyList()) + betweens[name]!!
            } else {
                throw IllegalArgumentException("Unexpected line $line")
            }
        }
        val definedLocations = listOf(locations.keys, betweens.keys, froms.keys).flatten().toSet()
        val notDefinedLocations = listOf(
            betweens.values.map { listOf(it.a, it.b) }.flatten(),
            froms.values.map { it.location }
        ).flatten().filter { !definedLocations.contains(it) }.toSet()

        return LocationInstructions(
            locations, betweens, froms, notDefinedLocations,
            touchedBw, touchedFrom
        )
    }
}

data class LocationInstructions(
    private val locations: MutableMap<String, Point>,
    private val betweens: Map<String, Between>,
    private val froms: Map<String, From>,
    
    private val notDefinedLocations: Set<String>,
    val touchedBw: MutableMap<String, List<Between>>,
    val touchedFrom: MutableMap<String, List<From>>
) {

    fun findLocation(name: String, prev: Set<String> = emptySet()): Point {
        if (locations.containsKey(name)) {
            return locations[name]!!
        }
        if (prev.contains(name)) {
            throw IllegalArgumentException("Recursive cycle: $name, queue: $prev")
        }
        if (betweens.containsKey(name)) { // find
            val between = betweens[name]!!
            val pointA = findLocation(between.a, prev + name)
            val pointB = findLocation(between.b, prev + name)
            val delta = (pointB - pointA) / 2
            val bPoint = pointA + delta
            locations[name] = pointB
            return bPoint
        }
        if (froms.containsKey(name)) {
            val from = froms[name]!!
            val locationPoint = findLocation(from.location, prev + name)
            val fromPoint = locationPoint + from.delta
            locations[name] = fromPoint
            return fromPoint
        }
        if (notDefinedLocations.contains(name)) {
            if (touchedFrom.containsKey(name)) {
                val variants = touchedFrom[name]!!.filter {!prev.contains(it.def)}
                if (variants.size > 1) {
                    println("$name - has many variants: $variants")
                }
                val v = variants.first() // here can be problems... TODO: check
                val reversedFrom = v.reverse()
                val locationPoint = findLocation(reversedFrom.location, prev + name)
                val fromPoint = locationPoint + reversedFrom.delta
                locations[name] = fromPoint
                return fromPoint
            }
            println("fuck!")
        }
        throw IllegalArgumentException("Location $name not exist")
    }
}

data class Between(
    val a: String,
    val b: String,
    val def: String
)

data class From(
    val location: String,
    val delta: Point,
    val def: String
) {
    fun reverse(): From = From(def, -delta, location)
}
