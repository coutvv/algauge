package com.lomovtsev.wiki

import java.util.*

private const val DEFAULT_INIT_CAPACITY = 16
private val NULL_OBJECT = Object()

class Stack {
    private var elements: Array<Any>
    private var size = 0

    init {
        elements = Array(DEFAULT_INIT_CAPACITY) { NULL_OBJECT }
    }
    
    fun push(e: Any) {
        ensureCapacity()
        elements[size++] = e
    }
    
    fun pop(): Any {
        if (size == 0) {
            throw EmptyStackException()
        }
        return elements[--size]
    }
    
    private fun ensureCapacity() {
        if (elements.size == size) {
            elements = Array(size * 2 + 1) { index -> 
                if (index < size) {
                    elements[index]
                } else {
                    NULL_OBJECT
                }
            }
        }
    }
}
