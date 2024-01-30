package com.lomovtsev.booking

import java.time.LocalDate
import java.time.LocalTime

class MyCalendar: SlotCalendar, RuleCalendar {

    private val slots = mutableListOf<Slot>()
    override fun findSlots(date: LocalDate): List<Slot> {
        return slots.filter { it.slotStatus == SlotStatus.FREE }.toList()
    }

    override fun bookEvent(event: Event): EditCalendarResult {

        val acquiredSlot = event.timeSlot()
        val freezeSlotCandidates = slots.filter { it.slotStatus == SlotStatus.FREE }
            .filter { it.isIntersect(event.timeSlot()) }

        if (acquiredSlot.isCompletedWith(freezeSlotCandidates)) {
            slots.removeAll(freezeSlotCandidates)
            val bookedSlots = freezeSlotCandidates.map { Slot(it.date, it.startTime, it.endTime, SlotStatus.BOOKED) }
            slots.addAll(bookedSlots) // TODO: create event entity in storage
            return EditCalendarResult.BOOKED
        } else {
            return EditCalendarResult.FAIL
        }
    }

    override fun cancelEvent(event: Event): EditCalendarResult {
        val unbookSlot = event.timeSlot()
        val unfreezeSlotCandidates = slots.filter { it.slotStatus == SlotStatus.BOOKED }
            .filter { it.isIntersect(event.timeSlot()) }

        if (unbookSlot.isCompletedWith(unfreezeSlotCandidates)) {
            slots.removeAll(unfreezeSlotCandidates)
            val bookedSlots = unfreezeSlotCandidates.map { Slot(it.date, it.startTime, it.endTime, SlotStatus.FREE) }
            slots.addAll(bookedSlots) // TODO: delete event entity in the storage
            return EditCalendarResult.UNBOOK
        } else {
            return EditCalendarResult.FAIL
        }
    }

    override fun generateSlots(term: Term) {
        slots.addAll(term.slots())
    }

    override fun createRule(rule: Rule) {
        TODO("Not yet implemented")
    }

    override fun editRule(rule: Rule) {
        TODO("Not yet implemented")
    }

    override fun getRules() {
        TODO("Not yet implemented")
    }
}


interface SlotCalendar {
    fun findSlots(date: LocalDate = LocalDate.now()): List<Slot>

    fun bookEvent(event: Event): EditCalendarResult

    fun cancelEvent(event: Event): EditCalendarResult

    fun generateSlots(term: Term)
}

interface RuleCalendar {
    fun createRule(rule: Rule)

    fun editRule(rule: Rule)

    fun getRules()
}

interface Term {
    fun slots(): List<Slot>
}

data class SingleDayTerm(
    val allDay: LocalDate = LocalDate.now()
): Term {

    private val daySlots = 24 * 6
    override fun slots(): List<Slot> {
        val result = mutableListOf<Slot>()
        for (i in 0 until daySlots) {
            val hour = i / 6
            val minute = (i % 6) * 10
            val startTime = LocalTime.of(hour, minute)
            result.add(Slot(
                allDay, startTime, startTime.plusMinutes(10)
            ))
        }
        return result
    }

}

class Rule

/**
 * TODO: refactor startTime & endTime to localDateTime periods
 */
data class Slot( // feel like period on a date
    val date: LocalDate = LocalDate.now(),
    val startTime: LocalTime,
    val endTime: LocalTime = startTime.plusMinutes(10),
    val slotStatus: SlotStatus = SlotStatus.FREE
) {
    fun isIntersect(otherSlot: Slot): Boolean {
        return otherSlot.startTime == this.startTime
                && otherSlot.endTime == this.endTime  // equals by fields for simplicity
    }

    /**
     * Check that slots filled with the period of this slot
     */
    fun isCompletedWith(slots: List<Slot>): Boolean {
        val supposePeriod = slots.compressToSlot() ?: return false

        return supposePeriod.startTime <= startTime && supposePeriod.endTime >= endTime
    }

}

enum class SlotStatus {
    FREE, BOOKED
}

/**
 * try to compress the list of slots to just one
 * slots should be on the one date!
 *
 * nullable if it can't be done
 */
fun List<Slot>.compressToSlot(): Slot? {
    if (this.size <= 1) return this.firstOrNull()
    val sorted = this.sortedBy { it.startTime }
    for (i in 0 until sorted.size - 1) {
        if (sorted[i].endTime != sorted[i+1].startTime) {
            return null
        }
    }
    return Slot(sorted.first().date, sorted.first().startTime, sorted.last().endTime)
}

interface Event {
    fun timeSlot(): Slot
}

data class SmallestEvent(
    val slot: Slot
): Event {
    override fun timeSlot(): Slot {
        return slot
    }
}

enum class EditCalendarResult {
    BOOKED, FAIL, UNBOOK
}