package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MinSleepDuration implements SleepAnalysisFunction<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult<>("Минимальная продолжительность сессии (в минутах)",
                sleepingSessions.stream()
                        .map(SleepingSession::getDuration)
                        .min(Duration::compareTo)
                        .map(Duration::toMinutes)
                        .orElseThrow(() -> new AnalysisException(
                                "Ошибка при попытке вычисления минимальной продолжительности сессии")));

    }

}
