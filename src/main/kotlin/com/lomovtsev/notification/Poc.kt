package com.lomovtsev.notification

import org.graphstream.graph.implementations.SingleGraph
import java.util.*
import java.util.function.Supplier


data class Payload(
    val userId: Long
)

open class Action {
    open fun apply(payload: Payload) {
    }

    open fun touchedEvents(): List<Event> = emptyList()
}

class ScheduleEventAction(val event: Event): Action() {
    override fun apply(payload: Payload) {
        TODO("Not yet implemented")
    }

    override fun touchedEvents(): List<Event> {
        return listOf(event)
    }
}

class SampleAction: Action() {
    // simple action, like sending email or whatsapp message
    override fun apply(payload: Payload) {
        TODO("Not yet implemented")
    }
}

object SendEmail : Action() {
    override fun apply(payload: Payload) {
        TODO("Not yet implemented")
    }
}

object SendWhatsAppMessage: Action() {
    override fun apply(payload: Payload) {
        TODO("Not yet implemented")
    }
}

class ConditionAction(
    val condition: Supplier<Boolean>,
    val then: Action,
    val elseThen: Action = NoAction
): Action() {
    // contain other actions
    override fun apply(payload: Payload) {
        TODO("Not yet implemented")
    }

    override fun touchedEvents(): List<Event> {
        return then.touchedEvents() + elseThen.touchedEvents()
    }
}

class CancelEventAction(val event: Event): Action() {

//    override fun touchedEvents(): List<Event> {
//        return listOf(event)
//    }
}

class ComplexActions(
    val actions: List<Action>
): Action() {
    override fun apply(payload: Payload) {
        actions.forEach { it.apply(payload) }
    }

    override fun touchedEvents(): List<Event> {
        return actions.flatMap { it.touchedEvents() }
    }
}

object NoAction: Action() {
    override fun apply(payload: Payload) {
        TODO("Not yet implemented")
    }

}

data class Script(
    val name: String,
    val events: Map<Event, List<Action>>
) {
    fun applyEvent(event: Event) {
        val eventActions = events.getOrElse(event) {
            throw IllegalStateException("There is no $event event in the script $name")
        }
        eventActions.forEach { eventActions.apply {  } }
    }
}

enum class Event {
    SUBSCRIPTION_DYING_14,
    DYING_10,
    DYING_7,
    DYING_5,
    EMAIL_TRIGGER,
    EMAIL_NOT_TRIGGERED,
    DYING_1,
    SUBSCRIPTION_DIED
}

fun mainExample() {
    System.setProperty("org.graphstream.ui", "swing")
    val graph = SingleGraph("Tutorial graph")

    val nodeA = graph.addNode("A" );
    nodeA.setAttribute("name", "Point A")
    graph.addNode("B" );
    graph.addNode("C" );


    graph.addEdge("AB", "A", "B");
    graph.addEdge("BC", "B", "C");
    graph.addEdge("CA", "C", "A");

    graph.display()
}

fun mainEventGraph() { // showing the dependency graph
    System.setProperty("org.graphstream.ui", "swing")

    val graph = SingleGraph("Tutorial graph")
//    graph.isStrict = false // forbidding cycles by default
    val script = generateProgrevGoev()
    script.events.keys.forEach{
        val node = graph.addNode(it.name)
        node.setAttribute("ui.label", it.name)
        if (it == Event.SUBSCRIPTION_DIED) {
            node.setAttribute("ui.class", "marked")
        }
    }
    script.events.forEach { (event, actions) ->
        actions.forEach { action ->
            action.touchedEvents().forEach { targetEvent->
                graph.addEdge(UUID.randomUUID().toString(), event.name, targetEvent.name)
            }
        }
    }
    makeBeauty(graph)
    graph.display()
}

fun main() {

}

fun makeBeauty(graph: SingleGraph) {
    val style ="""
        node {
            fill-color: blue;
        }
        node.marked {
            fill-color: red;
        }
    """.trimIndent()
    graph.setAttribute("ui.stylesheet", style)
}

fun generateProgrevGoev(): Script {
    val prolongationScriptEvents = mapOf(
        Event.SUBSCRIPTION_DYING_14 to listOf(
            SendEmail,
            ScheduleEventAction(Event.DYING_10)
        ),
        Event.DYING_10 to listOf(
           ConditionAction(
               { alreadyPaid() },
               NoAction,
               ComplexActions(listOf(
                   SendEmail,
                   ScheduleEventAction(Event.DYING_7)
               ))
           )
        ),
        Event.DYING_7 to listOf(
            ConditionAction(
                { alreadyPaid() },
                NoAction,
                ComplexActions(listOf(
                    SendWhatsAppMessage,
                    SendEmail,
                    ScheduleEventAction(Event.DYING_5)
                ))
            )
        ),
        Event.DYING_5 to listOf(
            ConditionAction(
                { alreadyPaid() },
                NoAction,
                ComplexActions(listOf(
                    SendEmail, // EMAIL_TRIGGERED
                    ScheduleEventAction(Event.EMAIL_NOT_TRIGGERED)
                ))
            )
        ),
        Event.EMAIL_TRIGGER to listOf(
            CancelEventAction(Event.EMAIL_NOT_TRIGGERED),
            ScheduleEventAction(Event.DYING_1)
        ),
        Event.EMAIL_NOT_TRIGGERED to listOf(
            CancelEventAction(Event.EMAIL_TRIGGER),
            SendWhatsAppMessage,
            ScheduleEventAction(Event.DYING_1),
        ),
        Event.DYING_1 to listOf(
            ConditionAction(
                { isCancelledProlongation() },
                NoAction,
                ConditionAction(
                    { alreadyPaid() },
                    NoAction,
                    ComplexActions(listOf(
                        SendEmail,
                        SendWhatsAppMessage,
                        ScheduleEventAction(Event.SUBSCRIPTION_DIED)
                    ))
                )
            )
        ),
        Event.SUBSCRIPTION_DIED to listOf(
            ConditionAction(
                { isCancelledProlongation() },
                NoAction,
                ConditionAction(
                    { alreadyPaid() },
                    NoAction,
                    ConditionAction(
                        { isMoreThan50MinutesDied() },
                        ConditionAction(
                            { isCancelledProlongation() },
                            NoAction,
                            ConditionAction(
                                { alreadyPaid() },
                                NoAction,
                                ComplexActions(listOf(
                                    SendEmail,
                                    SendWhatsAppMessage,
                                ))
                            )
                        ),
                        SendEmail
                    )
                )
            )
        )
    )

    return Script(
        "Цепочка прогрева перед продлением",
        prolongationScriptEvents
    )
}

fun alreadyPaid(): Boolean {
    // check subscription status
    return false
}

fun isCancelledProlongation(): Boolean {
    return true
}

fun isMoreThan50MinutesDied(): Boolean {
    return true
}