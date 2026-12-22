package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;
import ru.yandex.practicum.sleeptracker.utils.SleepUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class SleeplessNightsCount implements SleepAnalysisFunction<Long> {

    @Override
    public SleepAnalysisResult<Long> analyze(List<SleepingSession> sleepingSessions) {
        if (sleepingSessions.isEmpty()) {
            throw new AnalysisException("Невозможно определить период наблюдения без сессий сна.");
        }

        LocalDateTime firstSessionStart = sleepingSessions.getFirst().getStart();
        LocalDate lastSessionEndDate = sleepingSessions.getLast().getEnd().toLocalDate();

        long nightCount = ChronoUnit.DAYS.between(firstSessionStart.toLocalDate(), lastSessionEndDate);
        if (firstSessionStart.toLocalTime().isBefore(LocalTime.NOON)) {
            nightCount++;
        }

        long nightsWithSleep = sleepingSessions.stream()
                .flatMap(SleepUtils::getNightDates)
                .distinct()
                .count();
        return new SleepAnalysisResult<>("Количество бессонных ночей",
                nightCount - nightsWithSleep);
    }
}
