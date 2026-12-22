package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.functions.*;
import ru.yandex.practicum.sleeptracker.model.SleepingSession;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SleepTrackerApp {

    private static final List<SleepAnalysisFunction<?>> FUNCTIONS = List.of(
            new SleepSessionsCount(),
            new MinSleepDuration(),
            new MaxSleepDuration(),
            new AverageSleepDuration(),
            new BadSleepSessionsCount(),
            new SleeplessNightsCount(),
            new SleeperTypeAnalyzer());

    public static void main(String[] args) {
        if (args.length != 1 || args[0].isBlank()) {
            System.err.println("Укажите путь к файлу с логом сна одним аргументом.");
            return;
        }

        List<String> records;
        try {
            records = Files.readAllLines(Path.of(args[0]));
        } catch (IOException e) {
            System.err.println("Не удалось прочитать файл: " + args[0]);
            return;
        }

        List<SleepingSession> sleepingSessionList = records.stream()
                .filter(line -> !line.isBlank())
                .map(SleepingSession::new)
                .toList();

        if (sleepingSessionList.isEmpty()) {
            System.err.println("В файле нет записей о сне.");
            return;
        }

        FUNCTIONS.stream()
                .map(f -> f.analyze(sleepingSessionList))
                .forEach(result -> System.out.println(result.getMessage() + ": " + result.getResult()));
    }
}
