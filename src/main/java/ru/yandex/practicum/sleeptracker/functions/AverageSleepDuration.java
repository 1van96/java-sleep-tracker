package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class AverageSleepDuration implements SleepAnalysisFunction<Double> {

    @Override
    public SleepAnalysisResult<Double> analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult<>("Средняя продолжительность сессии (в минутах)",
                sleepingSessions.stream()
                        .map(SleepingSession::getDuration)
                        .collect(Collectors.averagingLong(Duration::toMinutes)));
    }

}
