package com.lomovtsev.advent.of.code2026

fun parseProgram(input: String): Program {
    val instructions = input.lines().map { line ->
        val parts = line.split(" ")
        val base = if (parts[2] == "acc") {
            RegAccumulate(parts[4].toLong())
        } else {
            RegSubtracter(parts[2].toLong())
        }
        if (parts.size > 5) {
            val comp = parts[8].toInt()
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
}

class RegAccumulate(val diff: Long) : Instruction {
    override fun apply(value: Long): Long = value + diff
}

class RegSubtracter(val diff: Long) : Instruction {
    override fun apply(value: Long): Long = diff - value
}

class IfContainer(val origin: Instruction, val predicate: (Long) -> Boolean) : Instruction {
    override fun apply(value: Long): Long = if (predicate.invoke(value)) {
        origin.apply(value)
    } else {
        value
    }
}

class Program(val instructions: List<Instruction>) {

    fun findLocationId(start: Long): Long {
        var acc = start
        for ((n, i) in instructions.withIndex()) {
            acc = i.apply(acc)
            println("$n\t->\t$acc")
        }
        return acc
    }

}
