package com.lomovtsev.advent.of.code2026

fun parseProgram(input: String): Program {
    val instructions = input.lines().map { line ->
        val parts = line.split(" ")
        val base =if (parts[2] == "acc") {
            RegAccumulate(parts[4].toInt())
        } else {
            RegSubtracter(parts[2].toInt())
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
    fun apply(value: Int): Int
}

class RegAccumulate(val diff: Int) : Instruction {
    override fun apply(value: Int): Int = value + diff
}

class RegSubtracter(val diff: Int) : Instruction {
    override fun apply(value: Int): Int = diff - value
}

class IfContainer(val origin: Instruction, val predicate: (Int) -> Boolean) : Instruction {
    override fun apply(value: Int): Int = if (predicate.invoke(value)) {
        origin.apply(value)
    } else {
        value
    }
}

class Program(val instructions: List<Instruction>) {

    fun findLocationId(start: Int): Int {
        var acc = start
        for ((n, i) in instructions.withIndex()) {
            acc = i.apply(acc)
            println("$n\t->\t$acc")
        }
        return acc
    }

}
