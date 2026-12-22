package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.util.List;

public class SleepSessionsCount implements SleepAnalysisFunction<Integer> {

    @Override
    public SleepAnalysisResult<Integer> analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult<>("Количество сессий сна", sleepingSessions.size());
    }

}
