package com.lomovtsev.after.tutgood.died.sync

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class DiedSync {
}

//@Synchronized // forbidden!!!
suspend fun criticalSection() {
    println("start")
    delay(10)
    println("end")
}

fun main() {
    val scope = CoroutineScope(Job())
    repeat(2) {
         scope.launch{ criticalSection() }
    }
}


