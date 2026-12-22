package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MaxSleepDurationTest {
    private final MaxSleepDuration function = new MaxSleepDuration();

    @Test
    void shouldReturnLongestSessionDurationInMinutes() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 14:15;01.10.25 15:00;NORMAL"),
                new SleepingSession("01.10.25 22:30;02.10.25 07:15;BAD"),
                new SleepingSession("02.10.25 23:00;03.10.25 06:00;GOOD")
        );

        assertEquals(525L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldReturnDurationOfSingleDaytimeSession() {
        SleepingSession session = new SleepingSession("01.10.25 14:50;01.10.25 15:10;GOOD");

        assertEquals(20L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldThrowAnalysisExceptionForEmptyList() {
        assertThrows(AnalysisException.class, () -> function.analyze(List.of()));
    }
}
