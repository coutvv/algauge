package com.lomovtsev.booking

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalTime

class RuleGuardianTest {

    @Test
    fun testNoRules() {
        val guardian = RuleGuardian(emptyList())
        val originalSlots = listOf(Slot(timePeriod = TimePeriod(LocalTime.now())))

        val enforcedRuleSlots = guardian.newComersSlots(originalSlots)

        Assertions.assertEquals(originalSlots, enforcedRuleSlots)
    }

    @Test
    fun testFutureSingleEventRule() {
        val date = LocalDate.now().plusDays(1)
        val timePeriod = TimePeriod(LocalTime.now())
        val futureEvent: Event = SmallestEvent(
            date = date,
            timePeriod = timePeriod
        )
        val guardian = RuleGuardian(listOf(Rule.FutureSingleEvent(futureEvent)))
        val originalSlots = listOf(Slot(date, timePeriod))

        val enforcedRuleSlots = guardian.newComersSlots(originalSlots)

        Assertions.assertNotEquals(originalSlots, enforcedRuleSlots)
        Assertions.assertEquals(1, enforcedRuleSlots.size)
        Assertions.assertEquals(SlotStatus.BOOKED, enforcedRuleSlots.first().status)
    }
}
