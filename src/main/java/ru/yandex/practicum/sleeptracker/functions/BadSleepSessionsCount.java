package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepQuality;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

public class BadSleepSessionsCount implements SleepAnalysisFunction<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult<>("Количество сессий с плохим качеством сна",
                sleepingSessions.stream()
                        .filter(ss -> SleepQuality.BAD.equals(ss.getSleepQuality()))
                        .count());
    }
}
