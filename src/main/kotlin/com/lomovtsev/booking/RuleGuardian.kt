package com.lomovtsev.booking

class RuleGuardian(
    private val rules: List<Rule>
) {

    fun newComersSlots(freeSlots: List<Slot>): List<Slot> {
        var slots = freeSlots
        for (rule in rules) {
            slots = rule.apply(slots)
        }
        return slots
    }
}

sealed class Rule {

    abstract fun apply(slots: List<Slot>): List<Slot>
    data class FutureSingleEvent(
        val event: Event
    ) : Rule() {
        override fun apply(slots: List<Slot>): List<Slot> {
            val intersected = slots.filter { it.date == event.date() }
                .filter { event.timeSlot().isIntersected(it.timePeriod) }
                .filter { it.status == SlotStatus.FREE }
            return if (intersected.isEmpty()) {
                return slots
            } else {
                val timeToBook = intersected.map { it.timePeriod }
                if (event.timeSlot().isSuitable(timeToBook)) {
                    slots.map {
                        if (intersected.contains(it)) {
                            Slot(it.date, it.timePeriod, SlotStatus.BOOKED)
                        } else {
                            it
                        }
                    }
                } else {
                    throw Exception()
                }
            }
        }
    }
}