package com.studytracker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Theme {
    LIGHT("Light"),
    DARK("Dark"),
    SYSTEM("System");

    private final String displayName;

    Theme(String displayName) {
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
    public static Theme fromValue(String value) {
        if (value == null) return null;
        for (Theme theme : values()) {
            if (theme.name().equalsIgnoreCase(value) || theme.displayName.equalsIgnoreCase(value)) {
                return theme;
            }
        }
        throw new IllegalArgumentException("Unknown Theme: " + value);
    }
}
