package com.ural;

public enum LaunchParameters {
    PHILOSOPHERS_COUNT(5), // количество философов за столом
    MAX_WAIT_MS(10), // максимальное время приема пищи философов
    DINNER_DURATION_IN_MS(500); // общее время трапезы философов

    private final int value;

    LaunchParameters(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
