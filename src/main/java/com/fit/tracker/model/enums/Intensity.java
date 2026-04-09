package com.fit.tracker.model.enums;

import lombok.Getter;

@Getter
public enum Intensity {
    VERY_LOW(1),
    LOW(2),
    MEDIUM(3),
    HIGH(4),
    VERY_HIGH(5);

    private final int value;

    Intensity(int value) {
        this.value = value;
    }
}
