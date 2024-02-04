package com.lomovtsev.booking

import java.time.LocalDate

/**
 * storage for slots and rules
 */
class Custodian {

    private val slots = mutableListOf<Slot>()

    /**
     * last date to which slots were generated
     */
    private val lastSlotDate: LocalDate = LocalDate.now()
}