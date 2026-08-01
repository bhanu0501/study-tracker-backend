package com.studytracker.dto;

import com.studytracker.enums.Theme;
import jakarta.validation.constraints.NotNull;

public class UpdateThemeRequest {

    @NotNull(message = "Theme cannot be null")
    private Theme theme;

    public UpdateThemeRequest() {
    }

    public UpdateThemeRequest(Theme theme) {
        this.theme = theme;
    }

    public Theme getTheme() {
        return theme;
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
    }
}
