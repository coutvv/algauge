package com.tutgood.booking

import net.fortuna.ical4j.model.*
import net.fortuna.ical4j.model.component.CalendarComponent
import net.fortuna.ical4j.model.component.VEvent
import net.fortuna.ical4j.model.property.ProdId
import net.fortuna.ical4j.model.property.RRule
import net.fortuna.ical4j.model.property.immutable.ImmutableCalScale
import net.fortuna.ical4j.model.property.immutable.ImmutableVersion
import net.fortuna.ical4j.transform.recurrence.Frequency
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalTime

class AlbertBookingTest {

    @Test
    fun simpleBooking() {
        val calendar = Calendar().withProdId("-//Ben Fortuna//iCal4j 1.0//EN")
            .withDefaults()
//            .withComponent(teachSchedule())
            .getFluentTarget()
        // create teacher scheduling

        // find a free slot

        // book the slot

    }

    private fun someSortOfCal(): Calendar? {

        val calendar = Calendar().withProdId("-//Ben Fortuna//iCal4j 1.0//EN")
            .withDefaults()
            .getFluentTarget()
        return calendar
    }

    private fun propertyList(): PropertyList {
        val result = PropertyList()
        result.addAll(
            listOf(
                ProdId("-//Ben Fortuna//iCal4j 1.0//EN"),
                ImmutableVersion.VERSION_2_0,
                ImmutableCalScale.GREGORIAN
            )
        )
        return result
    }

    private fun teachSchedule(): CalendarComponent {

        val recur = Recur(Frequency.WEEKLY, LocalDate.of(2024, 12, 31))
        recur.dayList.add(WeekDay.MO)
        recur.dayList.add(WeekDay.TU)
        recur.dayList.add(WeekDay.WE)
        recur.dayList.add(WeekDay.TH)
        recur.dayList.add(WeekDay.FR)

        val rRule = RRule(recur)
        val workingHours = VEvent(
            LocalTime.of(8, 0, 0),
            LocalTime.of(17, 0, 0),
            "Часы работы Преподавателя"
        )
        workingHours.getProperties<Property>().add(rRule)

        return workingHours
    }
}