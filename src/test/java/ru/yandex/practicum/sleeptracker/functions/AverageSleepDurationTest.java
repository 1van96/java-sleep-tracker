package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AverageSleepDurationTest {
    private final AverageSleepDuration function = new AverageSleepDuration();

    @Test
    void shouldAverageDaytimeAndOvernightSessionsInMinutes() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:00;02.10.25 07:00;GOOD"),
                new SleepingSession("02.10.25 14:00;02.10.25 14:30;NORMAL"),
                new SleepingSession("02.10.25 23:30;03.10.25 06:00;BAD")
        );

        assertEquals(300.0, function.analyze(sessions).getResult());
    }

    @Test
    void shouldPreserveFractionalMinutes() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 14:00;01.10.25 15:00;GOOD"),
                new SleepingSession("02.10.25 14:00;02.10.25 15:01;GOOD")
        );

        assertEquals(60.5, function.analyze(sessions).getResult());
    }

    @Test
    void shouldReturnZeroForEmptyList() {
        assertEquals(0.0, function.analyze(List.of()).getResult());
    }
}
