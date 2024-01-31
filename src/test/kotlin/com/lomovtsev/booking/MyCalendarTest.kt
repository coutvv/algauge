package com.lomovtsev.booking

import kotlinx.datetime.toLocalTime
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalTime

class MyCalendarTest {

    @Test
    fun bookingSlot() {
        val timePeriodToBook = TimePeriod(startTime = LocalTime.of(10, 0))
        val myCalendar: EventCalendar = MyCalendar()
        myCalendar.generateSlots(SingleDayTerm())

        val slots = myCalendar.findTime(LocalDate.now())
        val bookingResult = myCalendar.bookEvent(SmallestEvent(timePeriod = timePeriodToBook))

        val afterFreeSlots = myCalendar.findTime()
        Assertions.assertEquals(EditCalendarResult.BOOKED, bookingResult)
        Assertions.assertEquals(slots.size - 1, afterFreeSlots.size) // change to 1
        Assertions.assertFalse(afterFreeSlots.contains(timePeriodToBook))
    }

    @Test
    fun cancelEvent() {
        val timePeriodToBook = TimePeriod(startTime = LocalTime.of(10, 0))
        val myCalendar: EventCalendar = MyCalendar()
        myCalendar.generateSlots(SingleDayTerm())
        val slots = myCalendar.findTime(LocalDate.now())
        "10:00:00".toLocalTime() // TODO: move from java time to kotlin time
        val myTime = slots.first { it.startTime == LocalTime.of(10, 0) }
        val event = SmallestEvent(timePeriod = timePeriodToBook)
        val bookResult = myCalendar.bookEvent(event)
        val afterBookingSlots = myCalendar.findTime()

        val cancelResult = myCalendar.cancelEvent(event)

        val afterCancellingSlots = myCalendar.findTime()
        Assertions.assertEquals(EditCalendarResult.BOOKED, bookResult)
        Assertions.assertEquals(EditCalendarResult.UNBOOK, cancelResult)
        Assertions.assertEquals(slots.size - 1, afterBookingSlots.size) // change to 1
        Assertions.assertEquals(slots.size, afterCancellingSlots.size)
    }

    @Test
    fun testComplexSlotBookAndCancel() {

        val myCalendar: EventCalendar = MyCalendar()
        myCalendar.generateSlots(SingleDayTerm())

        val slots = myCalendar.findTime(LocalDate.now())

        val event = SmallestEvent(timePeriod = TimePeriod(
            startTime = LocalTime.of(10, 0),
            endTime = LocalTime.of(11, 0)
        ))
        val bookResult = myCalendar.bookEvent(event)
        val afterBookingSlots = myCalendar.findTime()

        val cancelResult = myCalendar.cancelEvent(event)

        val afterCancellingSlots = myCalendar.findTime()

        Assertions.assertEquals(EditCalendarResult.BOOKED, bookResult)
        Assertions.assertEquals(EditCalendarResult.UNBOOK, cancelResult)
        Assertions.assertEquals(slots.size - 6, afterBookingSlots.size) // change to 1
        Assertions.assertEquals(slots.size, afterCancellingSlots.size)
    }

}