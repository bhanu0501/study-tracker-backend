package com.studytracker.dto;

import com.studytracker.enums.AccentColor;
import jakarta.validation.constraints.NotNull;

public class UpdateAccentColorRequest {

    @NotNull(message = "Accent color cannot be null")
    private AccentColor accentColor;

    public UpdateAccentColorRequest() {
    }

    public UpdateAccentColorRequest(AccentColor accentColor) {
        this.accentColor = accentColor;
    }

    public AccentColor getAccentColor() {
        return accentColor;
    }

    public void setAccentColor(AccentColor accentColor) {
        this.accentColor = accentColor;
    }
}
