package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleeperType;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;
import ru.yandex.practicum.sleeptracker.utils.SleepUtils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SleeperTypeAnalyzer implements SleepAnalysisFunction<SleeperType> {
    private static final LocalTime LARK_BEDTIME = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKEUP = LocalTime.of(7, 0);
    private static final LocalTime OWL_BEDTIME = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKEUP = LocalTime.of(9, 0);

    @Override
    public SleepAnalysisResult<SleeperType> analyze(List<SleepingSession> sleepingSessions) {
        Map<LocalDate, List<SleepingSession>> nights = SleepUtils.groupSessionsByNight(sleepingSessions);
        Map<SleeperType, Long> sleeperTypeCount = nights.entrySet().stream()
                .collect(Collectors.groupingBy(
                        night -> classifyNight(night.getKey(), night.getValue()),
                        Collectors.counting()));

        long maxCount = sleeperTypeCount.values().stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(0);

        List<SleeperType> leaders = sleeperTypeCount.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .toList();
        SleeperType type = leaders.size() == 1 ? leaders.getFirst() : SleeperType.PIGEON;
        return new SleepAnalysisResult<>("Хронотип пользователя", type);
    }

    private SleeperType classifyNight(LocalDate morning, List<SleepingSession> sessions) {
        LocalDate evening = morning.minusDays(1);
        // Записи в логе упорядочены по времени.
        var start = sessions.getFirst().getStart();
        var end = sessions.getLast().getEnd();

        if (start.isBefore(evening.atTime(LARK_BEDTIME))
                && end.isBefore(morning.atTime(LARK_WAKEUP))) {
            return SleeperType.LARK;
        }
        if (start.isAfter(evening.atTime(OWL_BEDTIME))
                && end.isAfter(morning.atTime(OWL_WAKEUP))) {
            return SleeperType.OWL;
        }
        return SleeperType.PIGEON;
    }
}
