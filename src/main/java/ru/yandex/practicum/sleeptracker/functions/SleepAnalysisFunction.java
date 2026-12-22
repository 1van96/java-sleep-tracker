package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

@FunctionalInterface
public interface SleepAnalysisFunction<T> {
    SleepAnalysisResult<T> analyze(List<SleepingSession> sleepingSessions);
}
