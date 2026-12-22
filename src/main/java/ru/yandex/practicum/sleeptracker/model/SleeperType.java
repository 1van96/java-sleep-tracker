package ru.yandex.practicum.sleeptracker.model;

public enum SleeperType {

    OWL("Сова"),
    LARK("Жаворонок"),
    PIGEON("Голубь");

    final String name;

    SleeperType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
