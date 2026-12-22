package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleeperType;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;
import ru.yandex.practicum.sleeptracker.utils.SleepUtils;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeterminingSleeperType implements SleepAnalysisFunction<String> {

    @Override
    public SleepAnalysisResult<String> analyze(List<SleepingSession> sleepingSessions) {
        List<SleepingSession> nightWithSleep = SleepUtils.getNightsWithSleep(sleepingSessions);
        Map<SleeperType, Integer> sleeperTypeCount = new HashMap<>();
        nightWithSleep.forEach(n -> {
            LocalDate morning = n.getEnd().toLocalDate();
            LocalDate evening = morning.minusDays(1);
            if (n.getStart().isBefore(evening.atTime(22, 0))
                    && n.getEnd().isBefore(morning.atTime(7, 0))) {
                increaseCount(sleeperTypeCount, SleeperType.LARK);
            } else if (n.getStart().isAfter(evening.atTime(23, 0))
                    && n.getEnd().isAfter(morning.atTime(9, 0))) {
                increaseCount(sleeperTypeCount, SleeperType.OWL);
            } else {
                increaseCount(sleeperTypeCount, SleeperType.PIGEON);
            }
        });

        int maxCount = sleeperTypeCount.values().stream().mapToInt(Integer::intValue).max().orElse(0);
        List<SleeperType> leaders = sleeperTypeCount.entrySet().stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .toList();
        SleeperType type = leaders.size() == 1 ? leaders.getFirst() : SleeperType.PIGEON;
        return new SleepAnalysisResult<>("Хронотип пользователя", type.getName());
    }

    private void increaseCount(Map<SleeperType, Integer> sleeperTypeCount, SleeperType sleeperType){
        sleeperTypeCount.put(sleeperType, sleeperTypeCount.getOrDefault(sleeperType, 0) + 1);
    }

}
