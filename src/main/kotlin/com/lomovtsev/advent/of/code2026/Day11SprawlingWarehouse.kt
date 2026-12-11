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
                IfContainer(base) { v -> v < comp }
            } else {
                IfContainer(base) { v -> v > comp }
            }
        } else {
            base
        }
    }
    return Program(instructions)
}

interface Instruction {
    fun apply(value: Long): Long
    
    fun reverse(value: Long): List<Long>
}

class RegAccumulate(val diff: Long) : Instruction {
    override fun apply(value: Long): Long = value + diff
    override fun reverse(value: Long): List<Long> = listOf(value - diff)
}

class RegSubtracter(val diff: Long) : Instruction {
    override fun apply(value: Long): Long = diff - value
    override fun reverse(value: Long): List<Long> = listOf(diff - value)
}

class IfContainer(val origin: Instruction, val predicate: (Long) -> Boolean) : Instruction {
    override fun apply(value: Long): Long = if (predicate.invoke(value)) {
        origin.apply(value)
    } else {
        value
    }

    override fun reverse(value: Long): List<Long> {
        val reversed = origin.reverse(value).first()
        if (predicate(reversed) && !predicate(value)) {
            return listOf(value, reversed)
        } else if (predicate(reversed)) {
            return listOf(reversed)
        } else if (!predicate(value)) {
            return listOf(value)
        }
        return listOf() // invalid instruction, see Godel Theorem 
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
        var acc = setOf(result)
        for ((n, i) in instructions.reversed().withIndex()) {
            acc = acc.map { i.reverse(it) }.flatten().toSet()
//            println("${instructions.size - n}\t->\t$acc")
        }
        return acc.sorted()
    }

}
