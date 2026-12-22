package ru.yandex.practicum.sleeptracker.functions;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.model.SleeperType;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SleeperTypeAnalyzerTest {
    private final SleeperTypeAnalyzer function = new SleeperTypeAnalyzer();

    @Test
    void shouldReturnPigeonWhenSleepStartsAtElevenPm() {
        SleepingSession session = new SleepingSession("01.10.25 23:00;02.10.25 10:00;GOOD");

        assertEquals(SleeperType.PIGEON, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldReturnPigeonWhenSleepEndsAtNineAm() {
        SleepingSession session = new SleepingSession("01.10.25 23:30;02.10.25 09:00;GOOD");

        assertEquals(SleeperType.PIGEON, function.analyze(List.of(session)).getResult());
    }

    @Test
    void shouldIgnoreDaytimeSleepAndSleeplessNights() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 21:30;02.10.25 06:30;GOOD"),
                new SleepingSession("02.10.25 14:00;02.10.25 15:00;GOOD"),
                new SleepingSession("04.10.25 13:00;04.10.25 14:00;GOOD")
        );

        assertEquals(SleeperType.LARK, function.analyze(sessions).getResult());
    }

    @Test
    void shouldReturnPigeonWhenOwlAndLarkTie() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 21:30;02.10.25 06:30;GOOD"),
                new SleepingSession("02.10.25 23:30;03.10.25 10:00;GOOD")
        );

        assertEquals(SleeperType.PIGEON, function.analyze(sessions).getResult());
    }

    @Test
    void shouldChooseMostFrequentType() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 21:30;02.10.25 06:30;GOOD"),
                new SleepingSession("02.10.25 23:30;03.10.25 10:00;GOOD"),
                new SleepingSession("03.10.25 22:30;04.10.25 08:00;GOOD"),
                new SleepingSession("05.10.25 00:45;05.10.25 09:30;GOOD")
        );

        assertEquals(SleeperType.OWL, function.analyze(sessions).getResult());
    }

    @Test
    void shouldClassifyInterruptedSleepAsOneNight() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession("01.10.25 23:30;02.10.25 01:00;GOOD"),
                new SleepingSession("02.10.25 02:00;02.10.25 10:00;GOOD")
        );

        assertEquals(SleeperType.OWL, function.analyze(sessions).getResult());
    }
}
