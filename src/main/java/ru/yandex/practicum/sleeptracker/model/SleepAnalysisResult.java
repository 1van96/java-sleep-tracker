package ru.yandex.practicum.sleeptracker.model;

public class SleepAnalysisResult {

    private final String message;
    private final Object result;

    @Override
    public String toString() {
        return "SleepAnalysisResult{" +
                "message='" + message + '\'' +
                ", result='" + result + '\'' +
                '}';
    }

    public SleepAnalysisResult(String message, long result){
        this.message = message;
        this.result = result;
    }

    public SleepAnalysisResult(String message, String result){
        this.message = message;
        this.result = result;
    }
}
