package com.lomovtsev.wiki

sealed interface Impact

data class Culture(val description: String) : Impact

data class Order(val description: String) : Impact


sealed interface Government {
    fun produceImpact(): Impact
}

data object DemocracyGovernment : Government {
    override fun produceImpact(): Impact {
        return Culture("Original Movies")
    }

}

data object AuthoritarianGovernment : Government {
    override fun produceImpact(): Impact {
        return Order("Public Security")
    }

}

class State(
    private val name: String, 
    private val government: Government
) {
    fun work() {
        println("State $name has made impact: ${government.produceImpact()}")
    }
}

fun main() {
    
    val usa = State("USA", DemocracyGovernment)
    usa.work()
    
    val russia = State("Russia", AuthoritarianGovernment)
    russia.work()
}


