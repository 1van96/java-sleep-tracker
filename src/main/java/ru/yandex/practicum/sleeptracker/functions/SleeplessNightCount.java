package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.exceptions.AnalysisException;
import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;
import ru.yandex.practicum.sleeptracker.utils.SleepUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;

public class SleeplessNightCount implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sleepingSessions) {
        LocalDate startSessions = sleepingSessions.stream()
                .map(SleepingSession::getStart)
                .min(LocalDateTime::compareTo)
                .orElseThrow(() -> new AnalysisException("Ошибка при попытке вычисления даты начала отсчёта"))
                .toLocalDate();

        LocalDate endSessions = sleepingSessions.stream()
                .map(SleepingSession::getEnd)
                .max(LocalDateTime::compareTo)
                .orElseThrow(() -> new AnalysisException("Ошибка при попытке вычисления даты окончания отсчёта"))
                .toLocalDate();

        int nightCount = Period.between(startSessions, endSessions).getDays();
        int nightsWithSleep = SleepUtils.getNightsWithSleep(sleepingSessions).size();
        return new SleepAnalysisResult("Количество бессонных ночей",
                nightCount - nightsWithSleep);
    }


}
