package com.lomovtsev.advent.of.code2026

fun getAdventInput(filename: String): List<String> {
    return Thread.currentThread().contextClassLoader
        .getResourceAsStream("adventOfCode/$filename")!!
        .bufferedReader()
        .use { it.readLines() }
}
