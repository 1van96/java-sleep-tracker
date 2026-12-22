package ru.yandex.practicum.sleeptracker.utils;

import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

public class SleepUtils {

    public static List<SleepingSession> getNightsWithSleep(List<SleepingSession> sleepingSessions) {
        return sleepingSessions.stream()
                .filter(session -> getNightDates(session).findFirst().isPresent())
                .toList();
    }

    // Дата ночи — дата её полуночи. Учитываем пересечения с [00:00, 06:00).
    public static Stream<LocalDate> getNightDates(SleepingSession session) {
        return session.getStart().toLocalDate()
                .datesUntil(session.getEnd().toLocalDate().plusDays(1))
                .filter(date -> session.getStart().isBefore(date.atTime(6, 0))
                        && session.getEnd().isAfter(date.atStartOfDay()));
    }
}
