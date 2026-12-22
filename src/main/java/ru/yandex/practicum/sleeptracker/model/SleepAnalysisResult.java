package ru.yandex.practicum.sleeptracker.model;

public class SleepAnalysisResult<T> {

    private final String message;
    private final T result;

    public SleepAnalysisResult(String message, T result) {
        this.message = message;
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public T getResult() {
        return result;
    }

    @Override
    public String toString() {
        return "SleepAnalysisResult{" +
                "message='" + message + '\'' +
                ", result='" + result + '\'' +
                '}';
    }
}
