package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.functions.*;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SleepTrackerApp {

    static List<SleepAnalysisFunction> functions = List.of(
            new SleepSessionsCount(),
            new MinSleepSession(),
            new MaxSleepSession(),
            new AverageSleepSession(),
            new BadSleepSessionsCount(),
            new SleeplessNightCount(),
            new DeterminingSleeperType());

    public static void main(String[] args) throws IOException {
        String logPath = args[0];
        Path path = Path.of(logPath);
        List<String> records = Files.readAllLines(path);
        List<SleepingSession> sleepingSessionList = records.stream().map(SleepingSession::new).toList();
        functions.stream().map(f -> f.analyze(sleepingSessionList)).forEach(System.out::println);
    }
}