package ru.yandex.practicum.sleeptracker.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepingSession {
    private final LocalDateTime start;
    private final LocalDateTime end;
    private final SleepQuality sleepQuality;

    private static final DateTimeFormatter DATETIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public SleepingSession(String input) {
        String[] parts = input.split(";");
        this.start = LocalDateTime.parse(parts[0], DATETIME_FORMATTER);
        this.end = LocalDateTime.parse(parts[1], DATETIME_FORMATTER);
        this.sleepQuality = SleepQuality.valueOf(parts[2]);
    }

    public Duration getDuration() {
        return Duration.between(start, end);
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public SleepQuality getSleepQuality() {
        return sleepQuality;
    }
}
