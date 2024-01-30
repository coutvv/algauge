package com.lomovtsev.booking

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalTime

class MyCalendarTest {

    @Test
    fun bookingSlot() {
        val myCalendar: SlotCalendar = MyCalendar()
        myCalendar.generateSlots(SingleDayTerm())

        val slots = myCalendar.findSlots(LocalDate.now())
        val myTime = slots.first { it.startTime == LocalTime.of(10, 0) }

        val bookingResult = myCalendar.bookEvent(SmallestEvent(Slot(startTime = LocalTime.of(10, 0))))

        val afterFreeSlots = myCalendar.findSlots()

        Assertions.assertEquals(EditCalendarResult.BOOKED, bookingResult)
        Assertions.assertEquals(slots.size - 1, afterFreeSlots.size) // change to 1
        Assertions.assertFalse(afterFreeSlots.contains(myTime))
    }

    @Test
    fun cancelEvent() {

        val myCalendar: SlotCalendar = MyCalendar()
        myCalendar.generateSlots(SingleDayTerm())

        val slots = myCalendar.findSlots(LocalDate.now())
        val myTime = slots.first { it.startTime == LocalTime.of(10, 0) }
        val event = SmallestEvent(Slot(startTime = LocalTime.of(10, 0)))
        myCalendar.bookEvent(event)
        val afterBookingSlots = myCalendar.findSlots()

        val cancelResult = myCalendar.cancelEvent(event)

        val afterCancellingSlots = myCalendar.findSlots()

        Assertions.assertEquals(EditCalendarResult.UNBOOK, cancelResult)
        Assertions.assertEquals(slots.size - 1, afterBookingSlots.size) // change to 1
        Assertions.assertEquals(slots.size, afterCancellingSlots.size)
    }



}