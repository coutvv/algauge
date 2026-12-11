package com.lomovtsev.advent.of.code2026

fun parseProgram(input: String): Program {
    val instructions = input.lines().map { line ->
        val parts = line.split(" ")
        val base = if (parts[2] == "acc") {
            if (parts[4].length > 17) {
                println("WARNING!! ${parts[4]}")
            }
            RegAccumulate(parts[4].toLong())
        } else {
            if (parts[2].length > 17) {
                println("WARNING!! ${parts[2]}")
            }
            RegSubtracter(parts[2].toLong())
        }
        if (parts.size > 5) {
            val comp = parts[8].toLong()
            if (parts[8].length > 17) {
                println("WARNING!! ${parts[8]}")
            }
            if (parts[7] == "<") {
                IfContainer(base, InstructionPredicate(comp) { v -> v < comp })
            } else {
                IfContainer(base, InstructionPredicate(comp) { v -> v > comp })
            }
        } else {
            base
        }
    }
    return Program(instructions)
}

interface Instruction {
    fun apply(value: Long): Long

    fun reverse(value: Long): Long

    fun reverse(range: LongRange): List<LongRange> {
        val startReverse = reverse(range.first)
        val endInclusive = reverse(range.last)
        return listOf(LongRange(startReverse, endInclusive))
    }
}

class RegAccumulate(val diff: Long) : Instruction {
    override fun apply(value: Long): Long = value + diff
    override fun reverse(value: Long): Long = value - diff
}

class RegSubtracter(val diff: Long) : Instruction {
    override fun apply(value: Long): Long = diff - value
    override fun reverse(value: Long) = diff - value
}

data class InstructionPredicate(val threshold: Long, val predicate: (Long) -> Boolean) {
    fun invoke(value: Long): Boolean = predicate.invoke(value)
}

class IfContainer(val origin: Instruction, val predicate: InstructionPredicate) : Instruction {
    override fun apply(value: Long): Long = if (predicate.invoke(value)) {
        origin.apply(value)
    } else {
        value
    }

    override fun reverse(value: Long): Long {
        throw IllegalStateException("incorrect ifcontainer call")
    }
    
    private fun reverseRange(range: LongRange): LongRange {

        val start = origin.reverse(range.first)
        val end = origin.reverse(range.last)
        if (start <= end) {
            return LongRange(start, end)
        } else {
            return LongRange(end, start)
        }
    }

    override fun reverse(resRange: LongRange): List<LongRange> {
        val result = mutableListOf<LongRange>()
        val rootRange = reverseRange(resRange)
        if (rootRange.contains(predicate.threshold)) {
            if (predicate.invoke(predicate.threshold + 1)) {
                if (rootRange.contains(predicate.threshold + 1)) {
                    result.add(LongRange(predicate.threshold + 1, rootRange.last))
                }
            } else {
                if (rootRange.contains(predicate.threshold - 1)) {
                    result.add(LongRange(rootRange.first, predicate.threshold - 1))
                }
            }
        } else { // full add or full deny
            if (predicate.threshold > rootRange.last && predicate.invoke(rootRange.last)) {
                result.add(rootRange)
            } else if (predicate.threshold < rootRange.first && predicate.invoke(rootRange.first)) {
                result.add(rootRange)
            }
        }

        if (resRange.contains(predicate.threshold)) {
            if (!predicate.invoke(predicate.threshold + 1)) {
                result.add(LongRange(predicate.threshold, resRange.last))
            } else {
                result.add(LongRange(resRange.first, predicate.threshold))
            }
        } else { // full add or fully deny
            if (predicate.threshold > resRange.last && !predicate.invoke(resRange.last)) {
                result.add(resRange)
            } else if (predicate.threshold < resRange.first && !predicate.invoke(resRange.first)) {
                result.add(resRange)
            }
        }

        return result
    }

}

class Program(val instructions: List<Instruction>) {

    fun findLocationId(start: Long): Long {
        var acc = start
        for ((n, i) in instructions.withIndex()) {
            acc = i.apply(acc)
//            println("$n\t->\t$acc")
        }
        return acc
    }

    fun findRootOf(result: Long): List<Long> {
        var acc = listOf(LongRange(result, result))
        for ((n, i) in instructions.reversed().withIndex()) {
            val ranges = acc.map { i.reverse(it) }.flatten().sortedBy { it.first }
            acc = mergeRanges(ranges)
            println("${instructions.size - n}\t->\t$acc")
        }
        return acc.map { it.sorted() }.flatten()
    }

}

fun mergeRanges(sortedRanges: List<LongRange>): List<LongRange> {
    if (sortedRanges.size < 2) {
        return sortedRanges
    }
    val result = mutableListOf<LongRange>()
    var prev = sortedRanges.first()
    var i = 1
    do {
        val cur = sortedRanges[i]
        if (prev.contains(cur.first) || prev.last + 1 == cur.first) {
            prev = LongRange(prev.first, cur.last)
        } else {
            result.add(prev)
            prev = cur
        }
        i++
    } while (cur != sortedRanges.last())

    if (result.lastOrNull() != prev) {
        result.add(prev)
    }
    return result
}
