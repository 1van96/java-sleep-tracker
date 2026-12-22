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
    void shouldCountNightAsSleptWhenSessionStartsAfterMidnight() {
        SleepingSession session = new SleepingSession("01.10.25 02:00;01.10.25 05:00;GOOD");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldCountPreviousNightAsSleeplessWhenSleepStartsAtSeven() {
        SleepingSession session = new SleepingSession("01.10.25 07:00;01.10.25 11:00;GOOD");

        assertEquals(1L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldIncludePreviousNightWhenFirstSessionStartsJustBeforeNoon() {
        SleepingSession session = new SleepingSession("01.10.25 11:59;01.10.25 13:00;NORMAL");

        assertEquals(1L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldExcludePreviousNightWhenFirstSessionStartsAtNoon() {
        SleepingSession session = new SleepingSession("01.10.25 12:00;01.10.25 13:00;NORMAL");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldCountNightAsSleeplessWhenSessionEndsAtMidnight() {
        SleepingSession session = new SleepingSession("01.10.25 21:00;02.10.25 00:00;GOOD");

        assertEquals(1L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldRecognizeFirstMinuteOfNightAsSleep() {
        SleepingSession session = new SleepingSession("01.10.25 00:00;01.10.25 00:01;BAD");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldRecognizeLastMinuteOfNightAsSleep() {
        SleepingSession session = new SleepingSession("01.10.25 05:59;01.10.25 06:00;BAD");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldCountNightAsSleeplessWhenSessionStartsAtSix() {
        SleepingSession session = new SleepingSession("01.10.25 06:00;01.10.25 08:00;GOOD");

        assertEquals(1L, function.analyze(List.of(session)).getResult());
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
    void shouldIgnoreDaytimeSleepBetweenTwoNightsWithSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:00;02.10.25 07:00;GOOD"),
                new SleepingSession("03.10.25 14:00;03.10.25 15:00;NORMAL"),
                new SleepingSession("03.10.25 23:00;04.10.25 07:00;GOOD")
        );

        assertEquals(1L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldRecognizeBothNightsCoveredByOneSession() {
        SleepingSession session = new SleepingSession("01.10.25 23:00;03.10.25 01:00;BAD");

        assertEquals(0L, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldCountSleeplessNightsOverFullMonth() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 22:00;02.10.25 07:00;GOOD"),
                new SleepingSession("31.10.25 22:00;01.11.25 07:00;GOOD")
        );

        assertEquals(29L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldCountSleeplessNightAcrossYearBoundary() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("30.12.25 23:00;31.12.25 07:00;GOOD"),
                new SleepingSession("01.01.26 23:00;02.01.26 07:00;GOOD")
        );

        assertEquals(1L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldThrowAnalysisExceptionForEmptyList() {
        assertThrows(AnalysisException.class, () -> function.analyze(List.of()));
    }
}
