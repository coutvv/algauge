package com.tutgood.booking

import org.dhatim.fastexcel.reader.ReadableWorkbook
import org.junit.jupiter.api.Test
import java.io.FileInputStream
import java.io.InputStream

class SomeTest {
    @Test
    fun test() {
        val input =
            FileInputStream("/Users/roman/optisystems/wfmserver/wfmserver/src/main/resources/reports/results/timesheet_report.xls")
        val wb = ReadableWorkbook(input)
        
    }
}
