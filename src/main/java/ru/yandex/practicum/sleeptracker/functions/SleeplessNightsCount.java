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
        LocalDateTime firstSessionStart = sleepingSessions.stream()
                .map(SleepingSession::getStart)
                .min(LocalDateTime::compareTo)
                .orElseThrow(() -> new AnalysisException("Ошибка при попытке вычисления даты начала отсчёта"));

        LocalDate endSessions = sleepingSessions.stream()
                .map(SleepingSession::getEnd)
                .max(LocalDateTime::compareTo)
                .orElseThrow(() -> new AnalysisException("Ошибка при попытке вычисления даты окончания отсчёта"))
                .toLocalDate();

        long nightCount = ChronoUnit.DAYS.between(firstSessionStart.toLocalDate(), endSessions);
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
