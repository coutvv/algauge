package com.lomovtsev.booking

import java.time.LocalDate

/**
 * class for store slots and enforce the rules
 */
class SlotCustodian(
    // TODO: replace it with storage (may be there we should save state and generate)
    private val slots: MutableList<Slot>
) {
    fun findTime(date: LocalDate): List<TimePeriod> {
        return slots.filter { it.status == SlotStatus.FREE }
            .filter { it.date == date }
            .map { it.timePeriod }
    }

    fun bookTime(
        date: LocalDate, timePeriod: TimePeriod
    ): Boolean = attemptConsistencyChangeSlotsStatus(date, timePeriod, SlotStatus.FREE, SlotStatus.BOOKED)

    fun freeTime(
        date: LocalDate, timePeriod: TimePeriod
    ): Boolean = attemptConsistencyChangeSlotsStatus(date, timePeriod, SlotStatus.BOOKED, SlotStatus.FREE)

    private fun attemptConsistencyChangeSlotsStatus(
        date: LocalDate,
        timePeriod: TimePeriod,
        oldStatus: SlotStatus,
        newStatus: SlotStatus
    ): Boolean {
        val accessedSlots = findSlots(date, timePeriod, oldStatus)
        if (accessedSlots.isEmpty() || !slots.containsAll(accessedSlots)) {
            return false
        }
        val changedSlots = accessedSlots.map { Slot(it.date, it.timePeriod, newStatus) }
        slots.removeAll(accessedSlots)
        slots.addAll(changedSlots)
        return true
    }

    private fun findSlots(date: LocalDate, timePeriod: TimePeriod, status: SlotStatus): List<Slot> {
        val slotCandidates = slots.filter { it.status == status }
            .filter { it.date == date }
            .filter { it.timePeriod.isIntersected(timePeriod) }
        return if (timePeriod.isSuitable(slotCandidates.map { it.timePeriod })) {
            slotCandidates
        } else {
            emptyList()
        }
    }
}
