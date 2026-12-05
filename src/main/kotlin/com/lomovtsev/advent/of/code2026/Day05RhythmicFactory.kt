package com.lomovtsev.advent.of.code2026

class Day05RhythmicFactory {
    private val operations: List<Operation>
    constructor(rawOperations: String) {
        this.operations = rawOperations.split(" ").map { parseOperation(it) }
    }
    
    fun solve(): Long {
        val reachableNumbers = mutableSetOf<Long>()
        for (operation1 in operations) {
            val res1 = operation1.process(0)
            reachableNumbers.add(res1)
            for (operation2 in operations) {
                val res2 = operation2.process(res1)
                reachableNumbers.add(res2)
                for (operation3 in operations) {
                    val res3 = operation3.process(res2)
                    reachableNumbers.add(res3)
                }
            }
        }
        println(reachableNumbers.sorted())
        return reachableNumbers.sum()
    }
    
    fun solvePart2(): Long {
        val distinctNumbers = mutableSetOf<Long>()
        operateRecursive(0, distinctNumbers)
        println("PART2 size: ${distinctNumbers.size} values: \n${distinctNumbers.sorted()}")
        return distinctNumbers.sum()
    }
    
    private fun operateRecursive(value: Long, allReachableNumbers: MutableSet<Long>) {
        for (operation in operations) {
            val nextValue = operation.process(value)
            if (nextValue != value && nextValue < 10_000 && !allReachableNumbers.contains(nextValue)) {
                allReachableNumbers.add(nextValue)
                operateRecursive(nextValue, allReachableNumbers)
            }
        }
    }
}

sealed interface Operation {
    fun process(input: Long): Long
}

data class Press(val a: Long) : Operation {
    override fun process(input: Long): Long = if (input == 0L) {
        a
    } else {
        (("" + input) + a).toLong()
    }
}

data class Multiply(val a: Long) : Operation {
    override fun process(input: Long): Long {
        return input * a
    }
}

data class Divide(val a: Long) : Operation {
    override fun process(input: Long): Long {
        return input / a
    }
}

data class Replace(val a: String, val b: String) : Operation {
    override fun process(input: Long): Long =
        input.toString().replace(a, b).toLong()
}

class Octal() : Operation {
    override fun process(input: Long): Long = input.toString(8).toLong(10)
}

class Backspace() : Operation {
    override fun process(input: Long): Long = if (input < 10) {
        0L
    } else {
        input.toString().dropLast(1).toLong()
    }
}

fun parseOperation(rawOperation: String): Operation {
    val result = if (rawOperation.contains("oct")) {
        Octal()
    } else if (rawOperation.contains("bksp")) {
        Backspace()
    } else if (rawOperation.contains("*")) {
        val value = rawOperation.drop(2).dropLast(1).toLong()
        Multiply(value)
    } else if (rawOperation.contains("/")) {
        val value = rawOperation.drop(2).dropLast(1).toLong()
        Divide(value)
    } else if (rawOperation.contains("->")) {
        val values = rawOperation.drop(1).dropLast(1).split("->")
        Replace(values[0], values[1])
    } else {
        val value = rawOperation.drop(1).dropLast(1).toLong()
        Press(value)
    }

    return result
}
