package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SleeplessNightsCountTest {
    private final SleeplessNightsCount function = new SleeplessNightsCount();

    @Test
    void shouldRecognizeSleepAfterMidnight() {
        SleepingSession session = new SleepingSession("01.10.25 02:00;01.10.25 05:00;GOOD");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldExcludePreviousNightWhenFirstSessionStartsAtNoon() {
        SleepingSession session = new SleepingSession("01.10.25 12:00;01.10.25 13:00;NORMAL");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldCountNightWithoutSleepBetweenMidnightAndSix() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 21:00;02.10.25 00:00;GOOD"),
                new SleepingSession("02.10.25 06:00;02.10.25 08:00;NORMAL")
        );

        assertEquals(1L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldCountInterruptedSleepAsOneNight() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 02:00;GOOD"),
                new SleepingSession("02.10.25 03:00;02.10.25 06:00;BAD")
        );

        assertEquals(0L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldCountSleeplessNightsOverFullMonth() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.12.25 22:00;02.12.25 07:00;GOOD"),
                new SleepingSession("31.12.25 22:00;01.01.26 07:00;GOOD")
        );

        assertEquals(29L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldThrowAnalysisExceptionForEmptyList() {
        assertThrows(AnalysisException.class, () -> function.analyze(List.of()));
    }
}
