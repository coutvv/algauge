package com.lomovtsev.booking

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalTime

class EventCalendarTest {

    private lateinit var myCalendar : EventCalendar

    @BeforeEach
    fun setup() {
        val custodian = SlotCustodian(SingleDayTerm().slots().toMutableList())
        val myCalendar = MyCalendar(custodian)
        this.myCalendar = myCalendar
    }

    @Test
    fun bookingSlot() {
        val timePeriodToBook = TimePeriod(startTime = LocalTime.of(10, 0))

        val slots = myCalendar.findTime(LocalDate.now())
        val bookingResult = myCalendar.createEvent(SmallestEvent(timePeriod = timePeriodToBook))

        val afterFreeSlots = myCalendar.findTime()
        Assertions.assertEquals(EditCalendarResult.BOOKED, bookingResult)
        Assertions.assertEquals(slots.size - 1, afterFreeSlots.size) // change to 1
        Assertions.assertFalse(afterFreeSlots.contains(timePeriodToBook))
    }

    @Test
    fun cancelEvent() {
        val timePeriodToBook = TimePeriod(startTime = LocalTime.of(10, 0))
        val slots = myCalendar.findTime(LocalDate.now())

        val event = SmallestEvent(timePeriod = timePeriodToBook)
        val bookResult = myCalendar.createEvent(event)
        val afterBookingSlots = myCalendar.findTime()

        val cancelResult = myCalendar.cancelEvent(event)

        val afterCancellingSlots = myCalendar.findTime()
        Assertions.assertEquals(EditCalendarResult.BOOKED, bookResult)
        Assertions.assertEquals(EditCalendarResult.CANCELLED, cancelResult)
        Assertions.assertEquals(slots.size - 1, afterBookingSlots.size) // change to 1
        Assertions.assertEquals(slots.size, afterCancellingSlots.size)
    }

    @Test
    fun testComplexSlotBookAndCancel() {

        val slots = myCalendar.findTime(LocalDate.now())

        val event = SmallestEvent(timePeriod = TimePeriod(
            startTime = LocalTime.of(10, 0),
            endTime = LocalTime.of(11, 0)
        ))
        val bookResult = myCalendar.createEvent(event)
        val afterBookingSlots = myCalendar.findTime()

        val cancelResult = myCalendar.cancelEvent(event)

        val afterCancellingSlots = myCalendar.findTime()

        Assertions.assertEquals(EditCalendarResult.BOOKED, bookResult)
        Assertions.assertEquals(EditCalendarResult.CANCELLED, cancelResult)
        Assertions.assertEquals(slots.size - 6, afterBookingSlots.size) // change to 1
        Assertions.assertEquals(slots.size, afterCancellingSlots.size)
    }

}