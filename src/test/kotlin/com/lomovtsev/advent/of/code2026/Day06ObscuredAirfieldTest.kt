package com.lomovtsev.advent.of.code2026

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import kotlin.random.Random

class Day06ObscuredAirfieldTest {
    val solution = Day06ObscuredAirfield()


    @Test
    fun mid() {
        val example = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()

        val result = solution.gridMiddle(example)

        assertEquals(6, result)
    }

    @Test
    fun customMatrix() {
        val n = 7
        val m = 9
        val randomMatrix = randomMatrix(n, m)
        show(randomMatrix)
        val answer = randomMatrix[n/2][m/2]
        val randomInput = connections(randomMatrix)
        val result = solution.gridMiddle(randomInput)
        assertEquals(answer, result, {
            println()
            "answer: $answer"
        })
    }
    
    @Test
    fun simpleHugeMatrix() {
        val n = 7
        val m = 9
        val randomMatrix = simpleMatrix(n, m)
        show(randomMatrix)
        val answer = randomMatrix[n/2][m/2]
        val sequenceInput = connections(randomMatrix)
        val result = solution.gridMiddle(sequenceInput)
        assertEquals(answer, result, {
            println()
            "answer: $answer"
        }) 
    }
    
    @Test
    fun solvePart01() {
        val result = solution.gridMiddle(getInput())

        println(result)
    }


    private fun getInput(): String {
        return Thread.currentThread().contextClassLoader
            .getResourceAsStream("adventOfCode/day06input.txt")!!
            .bufferedReader()
            .use { it.readLines().filter { it.isNotEmpty() }.joinToString(separator = "\n") }
    }
    
    fun simpleMatrix(n: Int, m: Int): Array<IntArray> {
        if (n % 2 == 0 || m % 2 == 0) {
            throw error("you stupid! not even sizes allowed!!")
        }

        val matrix = Array(n) { IntArray(m) }
        
        var counter = 1
        for (i in 0 until n) {
            for (j in 0 until m) {
                matrix[i][j] = counter
                counter++
            }
        }
        return matrix
    }
    
    fun randomMatrix(n: Int, m: Int): Array<IntArray> { // should be not even! >= 3
        if (n % 2 == 0 || m % 2 == 0) {
            throw error("you stupid! not even sizes allowed!!")
        }
        val matrix = Array(n) { IntArray(m) }
        var number = 1
        while (number <= m * n) {
            val i = Random.nextInt(n)
            val j = Random.nextInt(m)
            if (matrix[i][j] == 0) {
                matrix[i][j] = number
                number++
            }
        }
        return matrix
    }

    private fun connections(matrix: Array<IntArray>): String {
        val lines = mutableSetOf<String>()
        for (i in 0 until matrix.size) {
            for (j in 0 until matrix[i].size) {
                val result = mutableListOf<Int>()
                if (i - 1 > 0) {
                    result.add(matrix[i - 1][j])
                }
                if (j - 1 > 0) {
                    result.add(matrix[i][j - 1])
                }
                if (i + 1 < matrix.size) {
                    result.add(matrix[i + 1][j])
                }
                if (j + 1 < matrix[0].size) {
                    result.add(matrix[i][j + 1])
                }
                val line = "" + matrix[i][j] + "-" + result.joinToString(",")
                lines.add(line)
            }
        }
        return lines.joinToString("\n")
    }
    
    private fun show(matrix: Array<IntArray>) {
        println("MATRIX:")
        for (i in matrix[0].indices) {
            print("---")
        }
        println()
        for (i in matrix.indices) {
            for (j in matrix[0].indices) {
                print(matrix[i][j])
                print("\t")
            }
            println()
        }
        for (i in matrix[0].indices) {
            print("---")
        }
        println()
    }
}
