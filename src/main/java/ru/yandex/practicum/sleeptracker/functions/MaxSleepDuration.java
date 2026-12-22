package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MaxSleepDuration implements SleepAnalysisFunction<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult<>("Максимальная продолжительность сессии (в минутах)",
                sleepingSessions.stream()
                        .map(SleepingSession::getDuration)
                        .max(Duration::compareTo)
                        .map(Duration::toMinutes)
                        .orElseThrow(() -> new AnalysisException(
                                "Ошибка при попытке вычисления максимальной продолжительности сессии")));

    }

}
