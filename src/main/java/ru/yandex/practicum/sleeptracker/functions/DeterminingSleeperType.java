package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.model.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.model.SleeperType;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;
import ru.yandex.practicum.sleeptracker.utils.SleepUtils;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeterminingSleeperType implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sleepingSessions) {
        List<SleepingSession> nightWithSleep = SleepUtils.getNightsWithSleep(sleepingSessions);
        Map<SleeperType, Integer> sleeperTypeCount = new HashMap<>();
        nightWithSleep.forEach(n -> {
            if (n.getStart().getHour() < 22 && n.getEnd().getHour() < 7){
                increaseCount(sleeperTypeCount, SleeperType.LARK);
            } else if (n.getEnd().getHour() < 9){
                increaseCount(sleeperTypeCount, SleeperType.PIGEON);
            } else {
                increaseCount(sleeperTypeCount, SleeperType.OWL);
            }
        });
        return new SleepAnalysisResult("Хронотип пользователя",
                sleeperTypeCount.entrySet().stream().max(Comparator.comparingInt(Map.Entry::getValue))
                        .orElse(Map.entry(SleeperType.PIGEON, 1)).getKey().getName());
    }

    private void increaseCount(Map<SleeperType, Integer> sleeperTypeCount, SleeperType sleeperType){
        sleeperTypeCount.put(sleeperType, sleeperTypeCount.getOrDefault(sleeperType, 0) + 1);
    }

}
