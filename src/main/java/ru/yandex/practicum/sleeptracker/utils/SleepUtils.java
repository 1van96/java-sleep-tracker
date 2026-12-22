package ru.yandex.practicum.sleeptracker.utils;

import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

public class SleepUtils {

    public static List<SleepingSession> getNightsWithSleep(List<SleepingSession> sleepingSessions){
        return sleepingSessions.stream()
                .filter(ss -> ss.getStart().getDayOfYear() < ss.getEnd().getDayOfYear()
                        || ss.getStart().getYear() < ss.getEnd().getYear()
                        || ss.getStart().getHour() < 6)
                .toList();
    }
}
