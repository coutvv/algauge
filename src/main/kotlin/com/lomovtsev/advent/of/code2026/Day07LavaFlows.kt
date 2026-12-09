package com.lomovtsev.advent.of.code2026

class Day07LavaFlows {

    fun find(input: String, locationName: String = "SHOVEL"): Point {
        val instructions = parse(input)
        return instructions.findLocation(locationName)!!
    }

    fun findByResolvedTree(input: String, locationName: String = "SHOVEL"): Point {
        val instructions = parse(input)
        instructions.resolveLocations()

        val uniqSynonyms = mutableSetOf<String>()
        val undefLocations = instructions.definedLocations.filter { !instructions.locations.contains(it) }
        val result = mutableSetOf<String>()
        undefLocations.forEach { undefLocation ->
            val locSyn = instructions.synonyms[undefLocation] ?: emptySet()
            if (locSyn.any { uniqSynonyms.contains(it) }) {
                // skip
            } else {
                uniqSynonyms.add(undefLocation)
                result.add(undefLocation)
            }
        }
        println(result)
        val finResult = instructions.findLocation(locationName)
        return finResult!!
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

    fun parse(input: String): LocationInstructions {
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
            locations, betweens, froms, notDefinedLocations, definedLocations
        )
    }
}

data class LocationInstructions(
    val locations: MutableMap<String, Point>,
    var betweens: MutableMap<String, List<Between>>,
    var froms: MutableMap<String, List<From>>,

    val notDefinedLocations: Set<String>,
    val definedLocations: Set<String>, // also all
    val synonyms: MutableMap<String, Set<String>> = findSynonyms(betweens.values.flatten(), froms.values.flatten()),
    val deltasFrom: Map<List<String>, Point> = froms.values.flatten().associate { it.interval() to it.delta },
    val straights: List<List<Between>> = StraightLine(betweens.values.flatten(), deltasFrom).findStraightBetweens(
        synonyms
    )
) {

    fun resolveLocations() {
        val steps = makeDependencyTree()
        for (i in 0 until steps.size) {
            val step = steps[i]
            var j = 0
            for (locId in step) {
                defineLocationSequence(locId)
                j++
            }
        }
        println("resolve locations done: ${locations.size}/${definedLocations.size}")
    }

    private fun makeDependencyTree(): List<Set<String>> {
        val result = mutableListOf<Set<String>>()

        val checkedLocations = mutableSetOf<String>()
        checkedLocations.addAll(locations.keys)

        var aliveFroms: Map<String, List<From>> = froms
        var aliveBw: Map<String, List<Between>> = betweens
        var aliveSynonyms: Map<String, Set<String>> = synonyms
        while (checkedLocations.size < definedLocations.size) {
            val nextStep = mutableSetOf<String>()

            aliveFroms = aliveFroms.filter { (name, from) -> !checkedLocations.contains(name) }
            val newCheckedFroms = aliveFroms.filter { (name, from) -> from.any { it.isResolved(checkedLocations) } }
            aliveBw = aliveBw.filter { (name, from) -> !checkedLocations.contains(name) }
            val newCheckedBw = aliveBw.filter { (name, bw) -> bw.any { it.isResolved(name, checkedLocations) } }
            aliveSynonyms = aliveSynonyms.filter { (name, synonyms) -> !checkedLocations.contains(name) }
            val newSynonyms =
                aliveSynonyms.filter { (name, synonyms) -> synonyms.any { checkedLocations.contains(it) } }
            val newBwDiff = aliveBw.values.flatten().map { bwIsDeltaDefined(it, checkedLocations) }
                .flatten()

            nextStep.addAll(newCheckedFroms.keys)
            checkedLocations.addAll(newCheckedFroms.keys)
            nextStep.addAll(newCheckedBw.keys)
            checkedLocations.addAll(newCheckedBw.keys)
            nextStep.addAll(newSynonyms.keys)
            checkedLocations.addAll(newSynonyms.keys)
            nextStep.addAll(newBwDiff)
            checkedLocations.addAll(newBwDiff)

            if (nextStep.isNotEmpty()) {
                println("alive from: ${aliveFroms.size}, alive bw: ${aliveBw.size}")
                result.add(nextStep)
            } else {
                println("zero shit...")
                break
            }
        }
        println("not defined froms: ${aliveFroms.size}")
        println("not defined bws: ${aliveBw.size}")
        println("not defined synonyms: ${aliveSynonyms.size}")

        println("----------------------------------------------------------------------------------------------------")
        locations.forEach { (name, p) ->
            println("$name is at $p")
        }
        println("----------------------------------------------------------------------------------------------------")
        aliveSynonyms.forEach { (name, syn) ->
            println("$name is $syn")
        }
        println("----------------------------------------------------------------------------------------------------")
        aliveFroms.values.flatten().distinct().forEach { println(it) }
        println("----------------------------------------------------------------------------------------------------")
        aliveBw.values.flatten().distinct().forEach { println(it) }
        println("----------------------------------------------------------------------------------------------------")

        return result
    }

    fun defineLocationSequence(name: String): Point? {
        if (locations.containsKey(name)) {
            return locations[name]!!
        }
        if (synonyms.containsKey(name)) {
            val synonymPoint = synonyms[name]!!.filter { locations.containsKey(it) }.map { locations[it] }.firstOrNull()
            if (synonymPoint != null) {
                defineLocation(name, synonymPoint)
                return synonymPoint
            }
        }
        if (froms.containsKey(name)) {
            for (from in froms[name]!!) {
                val locationPoint = locations[from.location]
                if (locationPoint != null) {
                    val fromPoint = locationPoint + from.delta
                    defineLocation(name, fromPoint)
                    return fromPoint
                }
            }
        }

        if (betweens.containsKey(name)) {
            for (between in betweens[name]!!) {
                val whatToFind = between.except(name)
                val p0 = locations[whatToFind[0]]
                val p1 = locations[whatToFind[1]]
                if (p0 != null && p1 != null) {
                    val result = between.calculate(name, p0, p1)
                    defineLocation(name, result)
                    return result
                }
                val zagadka = bwIsDeltaDefined(between)
                if (zagadka.isNotEmpty()) { // TODO: universalize algorithm
                    if (!zagadka.contains(between.mid)) {
                        val ab = between.interval()
                        val delta = deltasFrom[ab]!!
                        val mid = locations[between.mid]!!
                        val aPoint = mid - delta / 2
                        val bPoint = mid + delta / 2
                        defineLocation(between.a, aPoint)
                        defineLocation(between.b, bPoint)
                    } else if (!zagadka.contains(between.a)) {
                        val mb = between.except(between.a)
                        val delta = deltasFrom[mb]!!
                        val aPoint = locations[between.a]!!
                        val mPoint = aPoint + delta
                        val bPoint = mPoint + delta
                        defineLocation(between.mid, mPoint)
                        defineLocation(between.b, bPoint)
                    } else if (!zagadka.contains(between.b)) {
                        val am = between.except(between.b)
                        val delta = deltasFrom[am]!!
                        val bPoint = locations[between.b]!!
                        val aPoint = bPoint - (delta * 2)
                        val mPoint = bPoint - delta
                        defineLocation(between.a, aPoint)
                        defineLocation(between.mid, mPoint)
                    }
                }
            }
        }
        return null
    }

    private fun bwIsDeltaDefined(bw: Between, defined: Set<String> = locations.keys): List<String> {
        val ab = bw.interval()
        val am = bw.except(bw.b)
        val mb = bw.except(bw.a)
        if (defined.contains(bw.mid) && deltasFrom.containsKey(ab)) {
            return ab
        }
        if (defined.contains(bw.b) && deltasFrom.containsKey(am)) {
            return am
        }
        if (defined.contains(bw.a) && deltasFrom.containsKey(mb)) {
            return mb
        }
        return emptyList()
    }

    fun findLocation(name: String, prev: Set<String> = emptySet()): Point? {
        if (locations.containsKey(name)) {
            return locations[name]!!
        }
        val oneName = synonyms.getOrDefault(name, setOf(name)).first()
        if (synonyms.containsKey(name)) {
            for (synonym in synonyms[name]!!) {
                if (locations.containsKey(synonym)) {
                    val point = locations[synonym]!!
                    defineLocation(name, point)
                    return point
                }
            }
        }
        if (prev.contains(name)) {
            return null
        }
        if (froms.containsKey(oneName)) {
            for (from in froms[oneName]!!) {
                val locationPoint = findLocation(from.location, prev + oneName)
                if (locationPoint != null) {
                    val fromPoint = locationPoint + from.delta
                    defineLocation(name, fromPoint)
                    return fromPoint
                }
            }
        }

        if (betweens.containsKey(oneName)) {
            for (between in betweens[oneName]!!) {
                val whatToFind = between.except(oneName)
                val p0 = findLocation(whatToFind[0], prev + oneName)
                val p1 = findLocation(whatToFind[1], prev + oneName)
                if (p0 != null && p1 != null) {
                    val result = between.calculate(name, p0, p1)
                    defineLocation(name, result)
                    return result
                } else if (p0 != null || p1 != null) {
                    val zagadka = bwIsDeltaDefined(between) // jesus... wtf
                    if (zagadka.isNotEmpty()) { // TODO: universalize 
                        if (!zagadka.contains(between.mid)) {
                            val ab = between.interval()
                            val delta = deltasFrom[ab]!!
                            val mid = locations[between.mid]!!
                            val aPoint = mid - delta / 2
                            val bPoint = mid + delta / 2
                            defineLocation(between.a, aPoint)
                            defineLocation(between.b, bPoint)
                        } else if (!zagadka.contains(between.a)) {
                            val mb = between.except(between.a)
                            val delta = deltasFrom[mb]!!
                            val aPoint = locations[between.a]!!
                            val mPoint = aPoint + delta
                            val bPoint = mPoint + delta
                            defineLocation(between.mid, mPoint)
                            defineLocation(between.b, bPoint)
                        } else if (!zagadka.contains(between.b)) {
                            val am = between.except(between.b)
                            val delta = deltasFrom[am]!!
                            val bPoint = locations[between.b]!!
                            val aPoint = bPoint - (delta * 2)
                            val mPoint = bPoint - delta
                            defineLocation(between.a, aPoint)
                            defineLocation(between.mid, mPoint)
                        }
                    }
                }
            }
        }
//        throw IllegalArgumentException("can't find $name")
        return null
    }

    private fun defineLocation(name: String, point: Point) {
        locations[name] = point
        betweens.remove(name)
        froms.remove(name)
    }

    fun addSynonyms(meh: MutableMap<String, Set<String>>) {
        val result = synonyms
        meh.forEach { (source, set) ->
            synonyms[source] = synonyms.getOrDefault(source, emptySet()) + set
            set.forEach {
                synonyms[it] = synonyms.getOrDefault(it, setOf()) + set
            }
        }
        val synonymCloud = mutableListOf<MutableSet<String>>()
        result.forEach { (source, list) ->
            val prev = synonymCloud.filter { it.contains(source) || list.any { sy -> it.contains(sy) } }
            if (prev.isEmpty()) {
                synonymCloud.add((list + source).toMutableSet())
            } else if (prev.size == 1) {
                synonymCloud.first().addAll(list + source)
            } else { // merge!
                prev.forEach { synonymCloud.remove(it) }
                synonymCloud.add(prev.flatten().toMutableSet())
            }
        }
        synonymCloud.forEach { cloud ->
            cloud.forEach { syn ->
                synonyms[syn] = cloud
            }
        }
        this.betweens = this.betweens
            .filter { (loc, _) -> synonyms.getOrDefault(loc, setOf(loc)).first() == loc }
            .map { (loc, bws) ->
                loc to bws.map { it.convertBw(synonyms) }
            }.toMap().toMutableMap()
        this.froms = this.froms
            .filter { (loc, _) -> synonyms.getOrDefault(loc, setOf(loc)).first() == loc }
            .map { (loc, bws) ->
                loc to bws.map { it.convertBySynonyms(synonyms) }
            }.toMap().toMutableMap()
    }

}

fun findSynonyms(bws: List<Between>, froms: List<From>): MutableMap<String, Set<String>> {
    val result = mutableMapOf<String, Set<String>>()
    for (b1 in bws) {
        for (b2 in bws) {
            if (b1 != b2) {
                val syn = b1.isSynonyms(b2)
                if (syn != null) {
                    result[syn.first] = result.getOrDefault(syn.first, emptySet()) + syn.second
                    result[syn.second] = result.getOrDefault(syn.second, emptySet()) + syn.first
                }
            }
        }
    }
    for (f1 in froms) {
        for (f2 in froms) {
            if (f1 != f2) {
                val syn = f1.hasSynonyms(f2)
                if (syn != null) {
                    result[syn.first] = result.getOrDefault(syn.first, emptySet()) + syn.second
                    result[syn.second] = result.getOrDefault(syn.second, emptySet()) + syn.first
                }
            }
        }
    }

    val synonymCloud = mutableListOf<MutableSet<String>>()
    result.forEach { (source, list) ->
        val prev = synonymCloud.filter { it.contains(source) || list.any { sy -> it.contains(sy) } }
        if (prev.isEmpty()) {
            synonymCloud.add((list + source).toMutableSet())
        } else if (prev.size == 1) {
            synonymCloud.first().addAll(list + source)
        } else { // merge!
            prev.forEach { synonymCloud.remove(it) }
            synonymCloud.add(prev.flatten().toMutableSet())
        }
    }
    synonymCloud.forEach { cloud ->
        cloud.forEach { syn ->
            result[syn] = cloud
        }
    }
    return result
}

data class StraightLine(
    val bws: List<Between>,
    val deltas: Map<List<String>, Point>
) {
    fun findStraightBetweens(
        synonymCloud: Map<String, Set<String>> = emptyMap()
    ): List<List<Between>> {
        val straightBw = mutableMapOf<Between, MutableList<Between>>()
        val comparableBw = bws.map { it.convertBw(synonymCloud) }
        for ((i, mainBw) in comparableBw.withIndex()) {
            for (j in i until comparableBw.size) {
                val additionalBw = comparableBw[j]
                if (mainBw.isOnStraightLine(additionalBw)) {
                    val candidate = straightBw.getOrDefault(mainBw, mutableListOf(mainBw))
                    straightBw[additionalBw] = candidate
                    candidate.add(additionalBw)
                }
            }
        }
        return straightBw.values.map { it.distinct() }.filter { it.size > 2 }.distinct()
    }
}

data class Between(
    val a: String,
    val b: String,
    val mid: String
) {
    fun convertBw(synonymCloud: Map<String, Set<String>>): Between {
        val synA = synonymCloud.getOrDefault(a, setOf(a)).first()
        val synB = synonymCloud.getOrDefault(b, setOf(b)).first()
        val synMid = synonymCloud.getOrDefault(mid, setOf(mid)).first()
        return Between(synA, synB, synMid)
    }

    fun allIntervals(): Set<Set<String>> {
        return setOf(
            setOf(a, b),
            setOf(a, mid),
            setOf(b, mid)
        )
    }

    fun isOnStraightLine(other: Between): Boolean {
        val otherIntervals = other.allIntervals()
        return this.allIntervals().any { otherIntervals.contains(it) }
    }

    fun isSynonyms(other: Between): Pair<String, String>? {
        if (a != other.a) {
            if (b == other.b && mid == other.mid || b == other.mid && mid == other.b) {
                return Pair(a, other.a)
            }
        }
        if (b != other.b && (mid == other.mid && a == other.a || mid == other.a && a == other.mid)) {
            return Pair(b, other.b)
        }
        if (mid != other.mid && (b == other.b && a == other.a || b == other.a && a == other.b)) {
            return Pair(mid, other.mid)
        }
        return null
    }

    fun except(name: String): List<String> {
        return when (name) {
            mid -> listOf(a, b)
            a -> listOf(b, mid)
            b -> listOf(a, mid)
            else -> throw IllegalArgumentException("Location $name not found")
        }
    }

    fun interval(): List<String> {
        return listOf(a, b)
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

    fun isResolved(name: String, checked: Set<String>): Boolean {
        if (mid == name) {
            return checked.contains(a) && checked.contains(b)
        }
        if (name == a) {
            return checked.contains(mid) && checked.contains(b)
        }
        if (name == b) {
            return checked.contains(a) && checked.contains(mid)
        }
        println("wrong between $this for $name")
        return false
    }

    fun locations(): Set<String> {
        return setOf(a, mid, b)
    }

    override fun toString(): String {
        return "$mid is between $a and $b"
    }
}

data class From(
    val location: String,
    val delta: Point,
    val def: String
) {

    fun convertBySynonyms(synonymCloud: Map<String, Set<String>>): From {
        val synLoc = synonymCloud.getOrDefault(location, setOf(location)).first()
        val synDef = synonymCloud.getOrDefault(def, setOf(def)).first()
        return From(synLoc, delta, synDef)
    }

    fun hasSynonyms(other: From): Pair<String, String>? {
        if (delta == other.delta) {
            if (location == other.location && def != other.def) {
                return Pair(def, other.def)
            }
            if (def == other.def && location != other.location) {
                return Pair(location, other.location)
            } else {
                val noshit = 1L
            }
        }
        return null
    }

    fun reverse(): From = From(def, -delta, location)

    fun isResolved(checked: Set<String>): Boolean {
        return checked.contains(location)
    }

    override fun toString(): String {
        return "$def is $delta from $location"
    }

    fun interval(): List<String> {
        return listOf(location, def)
    }
}
