package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class AverageSleepSession implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sleepingSessions) {
        return new SleepAnalysisResult("Средняя продолжительность сессии (в минутах)",
                sleepingSessions.stream()
                        .map(ss -> Duration.between(ss.getStart(), ss.getEnd()))
                        .collect(Collectors.averagingLong(Duration::toMinutes))
                        .longValue());

    }

}
