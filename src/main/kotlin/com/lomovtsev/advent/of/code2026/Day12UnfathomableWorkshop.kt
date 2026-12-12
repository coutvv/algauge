package com.lomovtsev.advent.of.code2026

class Day12UnfathomableWorkshop {
    fun solvePart01() {
        
    }
    
    fun solvePart02() {
        
    }
}

fun parseWorkshopSchematic(input: String): Map<Char, Room> {
    val rooms = input.split("\n\n\n").map { roomRaw ->
        val parts = roomRaw.split("\n\n")
        val name = parts[0][6]
        val recMap = parts[1].toCharGrid()
        val munMap = parts[2].toCharGrid()
        Room(name, recMap, munMap)
    }.associateBy { it.name }
    return rooms
}

class Room(
    val name: Char,
    val recursiveMap: GridA<Char>,
    val mundaneMap: GridA<Char>
) 
