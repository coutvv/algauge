package com.lomovtsev.structural.bridge

import java.time.Duration
import java.time.LocalDateTime
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

class Bridge {
}

interface AlarmClock {
    fun start()
    fun stop()
}


class LockupAlarmClock(
    private val dateTime: LocalDateTime,
    private val alarmClockImpl: AlarmClockImpl
) : AlarmClock, AutoCloseable {

    private val scheduleExecutorService: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor()


    private val flag = AtomicBoolean(false)

    private lateinit var scheduledTask: ScheduledFuture<*>

    override fun start() {
        if (flag.get()) {
            println("can't start it is already")
        }
        val between = Duration.between(LocalDateTime.now(), dateTime)
        scheduledTask = scheduleExecutorService.schedule({
            alarmClockImpl.ring()
        }, between.toSeconds(), TimeUnit.SECONDS)
        flag.set(true)
    }

    override fun stop() {
        if (flag.get()) {
            scheduledTask.cancel(false)
            flag.set(false)
        }
    }

    override fun close() {
        scheduleExecutorService.shutdown()
    }

}

interface AlarmClockImpl {
    fun ring()

}

object ShellAlarmClock : AlarmClockImpl {
    override fun ring() {
        println("ring!!!")
    }

}

fun main() {
    val alarm = LockupAlarmClock(LocalDateTime.now().plusSeconds(5), ShellAlarmClock)

    alarm.use {
        it.start()
        println("wait for it")
        Thread.sleep(6_000)
    }
    println("end")
}
