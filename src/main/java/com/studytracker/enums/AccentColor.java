package com.studytracker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AccentColor {
    BLUE("Blue"),
    GREEN("Green"),
    PURPLE("Purple"),
    ORANGE("Orange"),
    RED("Red");

    private final String displayName;

    AccentColor(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @JsonValue
    public String toValue() {
        return name();
    }

    @JsonCreator
    public static AccentColor fromValue(String value) {
        if (value == null) return null;
        for (AccentColor color : values()) {
            if (color.name().equalsIgnoreCase(value) || color.displayName.equalsIgnoreCase(value)) {
                return color;
            }
        }
        throw new IllegalArgumentException("Unknown AccentColor: " + value);
    }
}
