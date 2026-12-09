package com.lomovtsev.advent.of.code2026

class Day08WordPass {

    fun solvePart01(input: String): String {
        val initState = parse(input)
        
        val passBuilder = PassBuilder(mutableListOf(initState.seed))
        
        var step = 0
        while (passBuilder.size < initState.start + initState.length) {
            passBuilder.makeStep(step)
            step++
        }
        return passBuilder.readSeedContinue(initState.start - 1, initState.length)
        // abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccdceacbedeacc
    }
    
    fun solveAlternatively(input : String, stepSize: Int): String {
        val initState = parse(input)
        val passBuilder = PassBuilder(mutableListOf(initState.seed))
        var step = 0
        while (step < stepSize) {
            passBuilder.makeStep(step)
            step++
        }
        println("size: ${passBuilder.size}")
        return ""
    }
    
    fun solveAndReturn(input: String): PassBuilder {
        val initState = parse(input)

        val passBuilder = PassBuilder(mutableListOf(initState.seed))

        var step = 0
        while (passBuilder.size < initState.start + initState.length) {
            passBuilder.makeStep(step)
            step++
        }
        return passBuilder
    }

    fun parse(input: String): InitState {
        val lines = input.lines()
        val seed = lines[0].split(": ")[1]
        val start = lines[1].split(": ")[1].toLong()
        val length = lines[2].split(": ")[1].toInt()
        return InitState(seed, start, length)
    }
}

data class PassBuilder(
    val lines: MutableList<String>,
    var size: Long = lines.sumOf { it.length.toLong() }
) {
    fun makeStep(i: Int) {
        val nextString = readSeedContinue(i.toLong(), i + 1)
        lines.add(nextString.reversed())
        size += nextString.length
    }

    fun readSeedContinue(start: Long, length: Int): String {
        var counter = 0L
        var i = 0
        do {
            counter += lines[i].length
            i++
        } while (counter < start)
        val startLineIndex = i - 1
        val firstIndexInside: Int = (start - (counter - lines[startLineIndex].length)).toInt() // may be problem

        val buffer = CharArray(length)
        var index: Int = firstIndexInside
        var lineIndex = startLineIndex
        var j = 0
        while (j < length) {
            if (index >= lines[lineIndex].length) {
                lineIndex++
                index = 0
            }
            buffer[j] = lines[lineIndex][index]
            index++
            j++
        }
        return buffer.joinToString("")
    }
}


data class InitState(
    val seed: String,
    val start: Long,
    val length: Int
) 
