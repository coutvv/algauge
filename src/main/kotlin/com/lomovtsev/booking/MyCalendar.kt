package com.lomovtsev.booking

import java.time.LocalDate
import java.time.LocalTime

class MyCalendar: EventCalendar, RuleCalendar, BookingCalendar {

    private val slots = mutableListOf<Slot>()
    private val events = mutableListOf<Event>()

    override fun findTime(date: LocalDate): List<TimePeriod> {
        return slots.filter { it.status == SlotStatus.FREE }
            .filter { it.date == date }
            .map { it.timePeriod } // TODO: collapse all them
    }

    override fun createEvent(event: Event): EditCalendarResult {

        val acquiredTimePeriod = event.timeSlot()
        val freezeSlotCandidates = slots.filter { it.status == SlotStatus.FREE }
            .filter { it.date == event.date() }
            .filter { it.timePeriod.isIntersected(acquiredTimePeriod) }

        if (acquiredTimePeriod.isSuitable(freezeSlotCandidates.map { it.timePeriod })) {
            slots.removeAll(freezeSlotCandidates)
            val bookedSlots = freezeSlotCandidates.map { Slot(it.date, it.timePeriod, SlotStatus.BOOKED) }
            slots.addAll(bookedSlots)
            events.add(event)
            return EditCalendarResult.BOOKED
        } else {
            return EditCalendarResult.FAIL
        }
    }

    override fun cancelEvent(event: Event): EditCalendarResult {
        val acquiredTimePeriod = event.timeSlot()
        val unfreezeSlotCandidates = slots.filter { it.status == SlotStatus.BOOKED }
            .filter { it.date == event.date() }
            .filter { it.timePeriod.isIntersected(acquiredTimePeriod) }

        if (acquiredTimePeriod.isSuitable(unfreezeSlotCandidates.map { it.timePeriod })) {
            slots.removeAll(unfreezeSlotCandidates)
            val bookedSlots = unfreezeSlotCandidates.map { Slot(it.date, it.timePeriod, SlotStatus.FREE) }
            slots.addAll(bookedSlots)
            events.remove(event)
            return EditCalendarResult.CANCELLED
        } else {
            return EditCalendarResult.FAIL
        }
    }

    override fun getEvents(date: LocalDate): List<Event> {
        return events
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


interface EventCalendar {
    fun findTime(date: LocalDate = LocalDate.now()): List<TimePeriod>

    fun createEvent(event: Event): EditCalendarResult

    fun cancelEvent(event: Event): EditCalendarResult

    fun getEvents(date: LocalDate = LocalDate.now()): List<Event>

}

interface BookingCalendar {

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

    private val daySlots = 24 * 6 - 1 // remove stupid slot 23:50 to 00:00 TODO: fix it!
    override fun slots(): List<Slot> {
        val result = mutableListOf<Slot>()
        for (i in 0 until daySlots) {
            val hour = i / 6
            val minute = (i % 6) * 10
            val startTime = LocalTime.of(hour, minute)
            val slotPeriod = TimePeriod(startTime, startTime.plusMinutes(10))
            result.add(Slot(allDay, slotPeriod))
        }
        return result
    }

}

class Rule

data class TimePeriod(
    val startTime: LocalTime,
    val endTime: LocalTime = startTime.plusMinutes(10),
) {

    init {
        if (startTime.isAfter(endTime)) {
            println("WARNING: endTime and startTime are vice versa <?> : $this")
            throw Exception("You stupid! You select wrong start and time")
        }
    }

    fun isIntersected(other: TimePeriod): Boolean {
        return inside(other)
                || currentInside(other)
                || partlyIntersection(other)
    }

    fun inside(other: TimePeriod): Boolean {
        return other.startTime >= this.startTime
                && other.endTime <= this.endTime
    }

    fun partlyIntersection(other: TimePeriod): Boolean {
        return other.endTime > this.startTime && other.endTime <= this.endTime
                || other.startTime >= this.startTime && other.startTime < this.endTime
    }

    fun currentInside(other: TimePeriod): Boolean {
        return other.inside(this)
    }

    fun outside(other: TimePeriod): Boolean { // no intersection
        return other.endTime <= this.startTime
                || other.startTime >= this.endTime
    }

    /**
     * @return this time period is suitable inside much more time periods
     */
    fun isSuitable(slots: List<TimePeriod>): Boolean {
        val supposePeriod = slots.collapse() ?: return false

        return supposePeriod.startTime <= startTime && supposePeriod.endTime >= endTime
    }
}

data class Slot( // feel like period on a date
    val date: LocalDate = LocalDate.now(),
    val timePeriod: TimePeriod,
    val status: SlotStatus = SlotStatus.FREE
) {

}

enum class SlotStatus {
    FREE, BOOKED
}

/**
 * try to collapse the list of slots to just one
 * slots should be on the one date!
 *
 * nullable if it can't be done
 */
fun List<TimePeriod>.collapse(): TimePeriod? {
    if (this.size <= 1) return this.firstOrNull()
    val sorted = this.sortedBy { it.startTime }
    for (i in 0 until sorted.size - 1) {
        if (sorted[i].endTime != sorted[i+1].startTime) {
            return null
        }
    }
    return TimePeriod(sorted.first().startTime, sorted.last().endTime)
}

interface Event {
    fun date(): LocalDate
    fun timeSlot(): TimePeriod
}

data class SmallestEvent(
    val date: LocalDate = LocalDate.now(),
    val timePeriod: TimePeriod
): Event {
    override fun date(): LocalDate {
        return date
    }

    override fun timeSlot(): TimePeriod {
        return timePeriod
    }
}

enum class EditCalendarResult {
    BOOKED, FAIL, CANCELLED
}