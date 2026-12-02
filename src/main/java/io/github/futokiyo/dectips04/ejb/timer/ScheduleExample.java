package io.github.futokiyo.dectips04.ejb.timer;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Timer;

/**
 * Demonstrates how to use the EJB's @Schedule.
 *
 */
@Singleton
public class ScheduleExample {

    @Schedule(second = "*/6", minute = "*", hour = "*", info = "ScheduleExample", persistent = true)
    public void persistentTimer(Timer timer) {
        TimeoutHandler.INSTANCE.accept(timer);
    }
}
