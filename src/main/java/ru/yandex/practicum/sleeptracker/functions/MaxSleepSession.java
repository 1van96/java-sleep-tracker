package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.Duration;
import java.util.List;

public class MaxSleepSession implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult("Максимальная продолжительность сессии (в минутах)",
                sleepingSessions.stream()
                        .map(ss -> Duration.between(ss.getStart(), ss.getEnd()))
                        .max(Duration::compareTo)
                        .map(Duration::toMinutes)
                        .orElseThrow(() -> new AnalysisException(
                                "Ошибка при попытке вычисления максимальной продолжительности сессии")));

    }

}
