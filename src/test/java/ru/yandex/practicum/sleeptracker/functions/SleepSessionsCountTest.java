package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SleepSessionsCountTest {
    private final SleepSessionsCount function = new SleepSessionsCount();

    @Test
    void shouldReturnZeroForEmptyList() {
        assertEquals(0, function.analyze(List.of()).getResult());
    }

    @Test
    void shouldCountEachSessionIncludingDaytimeSleepAndInterruptedSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 02:00;GOOD"),
                new SleepingSession("02.10.25 03:00;02.10.25 06:30;BAD"),
                new SleepingSession("02.10.25 14:00;02.10.25 15:00;NORMAL")
        );

        assertEquals(3, function.analyze(sessions).getResult());
    }
}
