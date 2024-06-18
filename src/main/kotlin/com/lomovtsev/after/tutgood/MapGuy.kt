package com.lomovtsev.after.tutgood

import kotlin.random.Random

class MapGuy(
    val s: String,
    val hashCode: Int = 1
) {

    override fun hashCode(): Int {
        return Random.nextInt() * 16 + hashCode
    }

    override fun equals(other: Any?): Boolean {
        if (other is MapGuy) {
            return other.s == s
        } 
        return false
    }
}

fun main() {
    val map = HashMap<MapGuy, String>()
    val m = MapGuy("sample")
    map.put(m, "first")
    map.put(m, "second")

    println(map.size)
}
