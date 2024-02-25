package com.lomovtsev.wiki

import kotlin.random.Random


interface Executor

interface Legislator

interface Judge

data class Governor( // TODO: rename to government
    val name: String,
    val executor: Executor,
    val legislator: Legislator,
    val judge: Judge
) {
    fun work() {
        println("Government $name is working!")
        println("Legislator $legislator set the Law")
        println("Executor $executor catch all criminals by the legislator laws")
        println("Judge $judge has sentenced all criminals to punishment")
    }
}

interface GovernmentFactory {
    fun createExecutor(): Executor

    fun createJudge(): Judge

    fun createLegislator(): Legislator

    /**
     * Template Method Pattern
     */
    fun createGovernment(name: String): Governor {
        return Governor(
            name,
            createExecutor(),
            createLegislator(),
            createJudge()
        )
    }
}

data class Monarch(
    val name: String
) : Judge, Executor, Legislator


// should be singleton?
object RussianMonarchyFactory : GovernmentFactory {

    private val ivanGrozny = Monarch("Иван Грозный")

    override fun createExecutor(): Executor {
        return ivanGrozny
    }

    override fun createJudge(): Judge {
        return ivanGrozny
    }

    override fun createLegislator(): Legislator {
        return ivanGrozny
    }

}

data class PresidentCandidate(
    val name: String,
    private val myJudgeGuy: Judge
) : Executor {
    fun setJudge(): Judge {
        return myJudgeGuy
    }
}

private val CONGRESS_MEMBER_COUNT = 535

data class Congress(
    val republicans: Int,
    val democrats: Int = CONGRESS_MEMBER_COUNT - republicans
) : Legislator

class AmericanElectorate(
    private val presidentCandidates: List<PresidentCandidate>
) {

    fun choosePresident(): PresidentCandidate {
        return presidentCandidates.random()// here should be logic of choosing the president
    }

    fun chooseParliament(): Legislator {
        val delta = Random.nextInt(15)
        return Congress(CONGRESS_MEMBER_COUNT / 2 - delta)
    }
}


class PresidentRepublicFactory(
    private val electorate: AmericanElectorate,
    private var currentPresident: PresidentCandidate
) : GovernmentFactory {

    override fun createExecutor(): Executor {
        currentPresident = electorate.choosePresident()
        return currentPresident
    }

    override fun createJudge(): Judge {
        return currentPresident.setJudge()
    }

    override fun createLegislator(): Legislator {
        return electorate.chooseParliament()
    }

}

data class ElectivePerson(
    val name: String
): Judge, Executor

data class Parliament(
    val description: String, // left, centrist or right parties
    val president: ElectivePerson,
    val judge: Judge
): Legislator

class EuropeanElectorate(
    val people: List<ElectivePerson>
) {
    fun chooseParliament(): Parliament {
        return Parliament(
            listOf("left", "centrist", "right").random(),
            people.random(),
            people.random()
        )
    }
}

class ParliamentRepublicFactory(
    private val electorate: EuropeanElectorate,
    private var electedParliament: Parliament
): GovernmentFactory {
    
    override fun createExecutor(): Executor {
        return electedParliament.president
    }

    override fun createJudge(): Judge {
        return electedParliament.judge
    }

    override fun createLegislator(): Legislator {
        electedParliament = electorate.chooseParliament()
        return electedParliament
    }

    /**
     * should be overridden because we should select parliament firstly
     */
    override fun createGovernment(name: String): Governor {
        val parliament = createLegislator()
        return Governor(name, createExecutor(), parliament, createJudge())
    }
}

fun main() {
    val biden = PresidentCandidate("Biden", ElectivePerson("Kamalla Harris"))
    
    val americanElectorate = AmericanElectorate(listOf(
        biden,
        PresidentCandidate("Trump", ElectivePerson("Obama"))
    ))
    
    val europeanElectorate = EuropeanElectorate(listOf(
        ElectivePerson("Boris Johnson"),
        ElectivePerson("Princess Diane"),
        ElectivePerson("Jack Shirak"),
        ElectivePerson("Viktor Orban"),
        ElectivePerson("Floda Reltih"),
        ElectivePerson("Green Sky"),
    ))
    
    mapOf(
        "Rus" to RussianMonarchyFactory,
        "USA" to PresidentRepublicFactory(americanElectorate, biden),
        "Deutschland" to ParliamentRepublicFactory(europeanElectorate, Parliament("Communists",
            ElectivePerson("Climate Liar"),
            ElectivePerson("War Criminal"),
        ))
    ).map { (country, govFactory) ->  
        govFactory.createGovernment(country)
    }.forEach { 
        it.work() 
    }
    
}
