package com.lomovtsev.booking

import java.time.LocalDate
import java.time.LocalTime

class MyCalendar(
    private val slotCustodian: SlotCustodian
) : EventCalendar {

    private val events = mutableListOf<Event>()

    override fun findTime(date: LocalDate): List<TimePeriod> = slotCustodian.findTime(date);

    override fun createEvent(event: Event): EditCalendarResult {
        return if (slotCustodian.bookTime(event.date(), event.timeSlot())) {
            events.add(event)
            EditCalendarResult.BOOKED
        } else {
            EditCalendarResult.FAIL
        }

    }

    override fun cancelEvent(event: Event): EditCalendarResult {
        return if (slotCustodian.freeTime(event.date(), event.timeSlot())) {
            events.remove(event)
            EditCalendarResult.CANCELLED
        } else {
            EditCalendarResult.FAIL
        }
    }

    override fun getEvents(date: LocalDate): List<Event> {
        return events
    }

}


interface EventCalendar {
    fun findTime(date: LocalDate = LocalDate.now()): List<TimePeriod>

    fun createEvent(event: Event): EditCalendarResult

    fun cancelEvent(event: Event): EditCalendarResult

    fun getEvents(date: LocalDate = LocalDate.now()): List<Event>

}

data class SingleDayTerm(
    val allDay: LocalDate = LocalDate.now()
) {

    private val daySlots = 24 * 6 - 1 // remove stupid slot 23:50 to 00:00 TODO: fix it!
    fun slots(): List<Slot> {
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
        if (sorted[i].endTime != sorted[i + 1].startTime) {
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
) : Event {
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