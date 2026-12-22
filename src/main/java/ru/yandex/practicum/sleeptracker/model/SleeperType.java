package ru.yandex.practicum.sleeptracker.model;

public enum SleeperType {

    OWL("Сова"),
    LARK("Жаворонок"),
    PIGEON("Голубь");

    private final String name;

    SleeperType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
