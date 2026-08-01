package com.studytracker.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ActivityType {
    STUDY("Study"),
    REVISION("Revision"),
    PRACTICE("Practice"),
    MOCK_TEST("Mock Test"),
    PROJECT("Project"),
    READING("Reading"),
    VIDEO_LEARNING("Video Learning");

    private final String displayName;

    ActivityType(String displayName) {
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
    public static ActivityType fromValue(String value) {
        if (value == null) return null;
        for (ActivityType type : values()) {
            if (type.name().equalsIgnoreCase(value) || type.displayName.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown ActivityType: " + value);
    }
}
