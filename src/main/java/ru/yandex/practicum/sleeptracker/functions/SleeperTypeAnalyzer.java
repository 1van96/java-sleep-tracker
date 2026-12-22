package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleeperType;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;
import ru.yandex.practicum.sleeptracker.utils.SleepUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SleeperTypeAnalyzer implements SleepAnalysisFunction<String> {

    @Override
    public SleepAnalysisResult<String> analyze(List<SleepingSession> sleepingSessions) {
        Map<LocalDate, List<SleepingSession>> nights = SleepUtils.groupSessionsByNight(sleepingSessions);
        Map<SleeperType, Long> sleeperTypeCount = nights.entrySet().stream()
                .collect(Collectors.groupingBy(night -> classifyNight(night.getKey(), night.getValue()),
                        Collectors.counting()));

        long maxCount = sleeperTypeCount.values().stream().mapToLong(Long::longValue).max().orElse(0);
        List<SleeperType> leaders = sleeperTypeCount.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .toList();
        SleeperType type = leaders.size() == 1 ? leaders.getFirst() : SleeperType.PIGEON;
        return new SleepAnalysisResult<>("Хронотип пользователя", type.getName());
    }

    private SleeperType classifyNight(LocalDate morning, List<SleepingSession> sessions) {
        LocalDate evening = morning.minusDays(1);
        // Записи в логе упорядочены по времени.
        var start = sessions.getFirst().getStart();
        var end = sessions.getLast().getEnd();

        if (start.isBefore(evening.atTime(22, 0)) && end.isBefore(morning.atTime(7, 0))) {
            return SleeperType.LARK;
        }
        if (start.isAfter(evening.atTime(23, 0)) && end.isAfter(morning.atTime(9, 0))) {
            return SleeperType.OWL;
        }
        return SleeperType.PIGEON;
    }

}
