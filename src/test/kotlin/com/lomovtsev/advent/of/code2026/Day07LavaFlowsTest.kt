package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day07LavaFlowsTest {

    val example = """
        A is at 10606,13707
        B is +17,-161 from A
        C is -91,+60 from D
        E is at 10379,13888
        G is +0,-0 from H
        SHOVEL is between F and C
        F is at 9960,13817
        D is between E and B
    """.trimIndent()

    val solution = Day07LavaFlows()

    @Test
    fun findShovelExample() {
        val result = solution.find(example, "SHOVEL")

        assertEquals(Point(10185, 13797), result)
    }

    @Test
    fun solvePart01() {
        val input = getAdventInput("day07input.txt").joinToString("\n")
        val result = solution.find(input)

        println("result is $result")
        assertEquals(Point(10599, 11485), result)
    }

    @Test
    fun solvePart02() {
        val input = getAdventInput("day07input.txt").joinToString("\n")
        val result = solution.findByResolvedTree(input, "X")

        println("result is $result")
    }
    
    @Test
    fun findStraightBetweens() {
        val input = """
            B is between A and C
            C is between B and D
            A is 9,0 from D
            B is at 3,0
        """.trimIndent()
        val instructions = solution.parse(input)
        
        val allBws = instructions.betweens.values.flatten()
        val result = StraightLine(
            allBws, instructions.deltasFrom
        ).findStraightBetweens()
        
        assertEquals(1, result.size)
    }
    
    @Test
    fun findStraightsInInput() {

        val input = getAdventInput("day07input.txt").joinToString("\n")

        val instructions = solution.parse(input)

        val allBws = instructions.betweens.values.flatten()
        var i = 0
        var prevSynonyms = mapOf<String, Set<String>>()
        while (i < 900) {
            val result = StraightLine(
                allBws, instructions.deltasFrom
            ).findStraightBetweens(instructions.synonyms)
            val meh = findSynonyms(result.flatten(), instructions.froms.values.flatten()) // may be need more cycles? 
            instructions.addSynonyms(meh)
            if (meh == prevSynonyms) {
                break
            }
            prevSynonyms = meh
            i++
        }

        val finishHim = solution.findByResolvedTree(input, "X")
        println("result is $finishHim")
    }

}
