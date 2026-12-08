package com.lomovtsev.advent.of.code2026

class Day07LavaFlows {

    fun find(input: String, locationName: String = "SHOVEL"): Point {
        val instructions = parse(input)
        return instructions.findLocation(locationName)!!
    }

    private fun process(from: From, locations: MutableMap<String, Point>, froms: MutableMap<String, List<From>>) {
        if (locations.containsKey(from.def)) {
            return // skip
        }
        if (locations.containsKey(from.location)) {
            locations[from.def] = locations[from.location]!! + from.delta
        } else {
            froms[from.def] = froms.getOrDefault(from.def, emptyList()) + from
        }
    }

    private fun process(
        bw: Between, locations: MutableMap<String, Point>, bws: MutableMap<String, List<Between>>
    ) {
        if (locations.containsKey(bw.a) && locations.containsKey(bw.b)) {
            locations[bw.mid] = bw.calculate(bw.mid, locations[bw.a]!!, locations[bw.b]!!)
            return
        }
        if (locations.containsKey(bw.a) && locations.containsKey(bw.mid)) {
            locations[bw.b] = bw.calculate(bw.b, locations[bw.a]!!, locations[bw.mid]!!)
            return
        }
        if (locations.containsKey(bw.mid) && locations.containsKey(bw.b)) {
            locations[bw.a] = bw.calculate(bw.a, locations[bw.b]!!, locations[bw.mid]!!)
            return
        }
        if (!locations.containsKey(bw.mid)) {
            bws[bw.mid] = bws.getOrDefault(bw.mid, emptyList()) + bw
        }
        if (!locations.containsKey(bw.a)) {
            bws[bw.a] = bws.getOrDefault(bw.a, emptyList()) + bw
        }
        if (!locations.containsKey(bw.b)) {
            bws[bw.b] = bws.getOrDefault(bw.b, emptyList()) + bw
        }
    }

    private fun parse(input: String): LocationInstructions {
        val locations = mutableMapOf<String, Point>()
        val betweens = mutableMapOf<String, List<Between>>()
        val froms: MutableMap<String, List<From>> = mutableMapOf()

        val rules = input.lines().filter { it.isNotBlank() }
        rules.filter { it.contains(" is at ") }.forEach { line ->
            val parts = line.split(" is at ")
            val name = parts[0]
            val xy = parts[1].split(",").map { it.toInt() }
            locations[name] = Point(xy[0], xy[1])
        }
        rules.filter { it.contains("from") }.forEach { line ->
            val parts = line.split(" is ")
            val name = parts[0]
            val relativeRule = parts[1].split(" from ")
            val relativeLocation = relativeRule[1]
            val dxdy = relativeRule[0].split(",").map { it.toInt() }
            val from = From(relativeLocation, Point(dxdy[0], dxdy[1]), name)
            process(from, locations, froms)
            process(from.reverse(), locations, froms)
        }
        rules.filter { it.contains("is between") }.forEach { line ->
            val parts = line.split(" is between ")
            val name = parts[0]
            val bLocs = parts[1].split(" and ")
            val locA = bLocs[0]
            val locB = bLocs[1]
            val result = Between(locA, locB, name)
            process(result, locations, betweens)
        }

        val definedLocations = listOf(locations.keys, betweens.keys, froms.keys).flatten().toSet()
        val notDefinedLocations = listOf(
            betweens.values.flatten().map { listOf(it.a, it.b) }.flatten(),
            froms.values.flatten().map { it.location }
        ).flatten().filter { !definedLocations.contains(it) }.toSet()

        return LocationInstructions(
            locations, betweens, froms, notDefinedLocations,
        )
    }
}

data class LocationInstructions(
    private val locations: MutableMap<String, Point>,
    private val betweens: Map<String, List<Between>>,
    private val froms: Map<String, List<From>>,

    private val notDefinedLocations: Set<String>
) {

    fun findLocation(name: String, prev: Set<String> = emptySet()): Point? {
        if (locations.containsKey(name)) {
            return locations[name]!!
        }
        if (prev.contains(name)) {
            println("cycling search go back!")
            return null
        }
        if (froms.containsKey(name)) {
            for (from in froms[name]!!) {
                val locationPoint = findLocation(from.location, prev + name)
                if (locationPoint != null) {
                    val fromPoint = locationPoint + from.delta
                    locations[name] = fromPoint
                    return fromPoint
                }
            }
        }

        if (betweens.containsKey(name)) {
            for (between in betweens[name]!!) {
                val whatToFind = between.whatToFind(name)
                val pointA = findLocation(whatToFind[0], prev + name)
                val pointB = findLocation(whatToFind[1], prev + name)
                if (pointA != null && pointB != null) {
                    val result = between.calculate(name, pointA, pointB)
                    locations[name] = result
                    return result
                }
            }
        }
        throw IllegalArgumentException("Location $name not exist")
    }
}

data class Between(
    val a: String,
    val b: String,
    val mid: String
) {
    fun whatToFind(name: String): List<String> {
        return when (name) {
            mid -> listOf(a, b)
            a -> listOf(b, mid)
            b -> listOf(a, mid)
            else -> throw IllegalArgumentException("Location $name not found")
        }
    }

    /**
     * p1 - a or b
     * p2 - mid or b
     */
    fun calculate(name: String, p1: Point, p2: Point): Point {
        if (name == mid) {
            val delta = (p2 - p1) / 2
            val bPoint = p1 + delta
            return bPoint
        } else {
            return p2 * 2 - p1
        }
    }
}

data class From(
    val location: String,
    val delta: Point,
    val def: String
) {
    fun reverse(): From = From(def, -delta, location)
}
