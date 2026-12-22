package ru.yandex.practicum.sleeptracker.utils;

import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class SleepUtils {
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    private SleepUtils() {
    }

    public static Map<LocalDate, List<SleepingSession>> groupSessionsByNight(List<SleepingSession> sleepingSessions) {
        return sleepingSessions.stream()
                .flatMap(session -> getNightDates(session).map(date -> Map.entry(date, session)))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())));
    }

    // Дата ночи — дата её полуночи. Учитываем пересечения с [00:00, 06:00).
    public static Stream<LocalDate> getNightDates(SleepingSession session) {
        return session.getStart().toLocalDate()
                .datesUntil(session.getEnd().toLocalDate().plusDays(1))
                .filter(date -> session.getStart().isBefore(date.atTime(NIGHT_END))
                        && session.getEnd().isAfter(date.atStartOfDay()));
    }
}
