package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MinSleepDurationTest {
    private final MinSleepDuration function = new MinSleepDuration();

    @Test
    void shouldReturnShortestSessionDurationInMinutes() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 07:00;GOOD"),
                new SleepingSession("02.10.25 14:15;02.10.25 15:00;NORMAL"),
                new SleepingSession("02.10.25 23:00;03.10.25 06:00;BAD")
        );

        assertEquals(45L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldReturnDurationOfSingleSessionAcrossMidnight() {
        SleepingSession session = new SleepingSession("31.12.25 23:50;01.01.26 01:05;GOOD");

        assertEquals(75L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldThrowAnalysisExceptionForEmptyList() {
        assertThrows(AnalysisException.class, () -> function.analyze(List.of()));
    }
}
