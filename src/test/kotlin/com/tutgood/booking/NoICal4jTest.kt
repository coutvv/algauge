package com.tutgood.booking

import biweekly.Biweekly
import biweekly.ICalendar
import biweekly.component.VEvent
import biweekly.io.TimezoneAssignment
import biweekly.io.TimezoneInfo
import biweekly.util.DayOfWeek
import biweekly.util.Duration
import biweekly.util.Frequency
import biweekly.util.Recurrence
import org.junit.jupiter.api.Test
import java.time.*
import java.util.*

class NoICal4jTest {
    @Test
    fun test() {
        val cal = ICalendar()
        val timeZone = TimezoneInfo()
        timeZone.defaultTimezone = TimezoneAssignment(
            TimeZone.getTimeZone(ZoneId.of("Europe/Moscow")),
            "Europe/Moscow"
        )
        cal.timezoneInfo = timeZone
        val event = createRegularEvent()
        cal.addEvent(event)
        cal.addEvent(createJustOnceEvent())

        val calendar = Biweekly.write(cal).go()

        println(calendar)

        val rawText = Biweekly.writeJson(cal).go()
        println(rawText)

    }


    private fun createRegularEvent(): VEvent {

        val event = VEvent()

        event.setDateStart(Date.from(
            LocalDateTime.of(LocalDate.now(), LocalTime.of(13, 0)).toInstant(zoneOffset)
        )) // should be same hour
        val duration = Duration.builder().hours(1).build()
        event.setDuration(duration)
        event.setSummary("My Summary")
        val recur = Recurrence.Builder(Frequency.WEEKLY).byDay(
            listOf(
                DayOfWeek.MONDAY,
                DayOfWeek.TUESDAY,
                DayOfWeek.WEDNESDAY,
                DayOfWeek.THURSDAY,
                DayOfWeek.FRIDAY
            )
        ).byHour(13).byMinute(0).bySecond(0).build()
        event.setRecurrenceRule(recur)
        return event
    }

    val zoneOffset = ZoneOffset.of("+03:00")
    private fun createJustOnceEvent(): VEvent {

        val event = VEvent()

        val date = Date.from(LocalDateTime.of(LocalDate.now(), LocalTime.of(16, 0)).toInstant(zoneOffset))
        event.setDateStart(date)
        event.setSummary("Just Once Event")


        return event
    }

//    private fun findTimeIsBusy(
//        calendar: ICalendar,
//        time: LocalDateTime
//    ): Boolean {
////        calendar.
//    }
}