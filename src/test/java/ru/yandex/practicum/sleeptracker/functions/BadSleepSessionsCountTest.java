package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BadSleepSessionsCountTest {
    private final BadSleepSessionsCount function = new BadSleepSessionsCount();

    @Test
    void shouldCountOnlyBadSessionsIncludingDaytimeSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:00;02.10.25 07:00;GOOD"),
                new SleepingSession("02.10.25 14:00;02.10.25 14:30;BAD"),
                new SleepingSession("02.10.25 23:30;03.10.25 06:00;BAD"),
                new SleepingSession("03.10.25 22:00;04.10.25 07:00;NORMAL")
        );

        assertEquals(2L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldReturnZeroWhenNoSessionsAreBad() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:00;02.10.25 07:00;NORMAL"),
                new SleepingSession("02.10.25 23:30;03.10.25 06:00;GOOD")
        );

        assertEquals(0L, function.analyze(sessions).getResult());
    }

    @Test
    void shouldReturnZeroForEmptyList() {
        assertEquals(0L, function.analyze(List.of()).getResult());
    }
}
