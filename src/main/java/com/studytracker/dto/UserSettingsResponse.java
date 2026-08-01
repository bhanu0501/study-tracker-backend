package com.studytracker.dto;

import com.studytracker.enums.AccentColor;
import com.studytracker.enums.FontSize;
import com.studytracker.enums.Theme;
import com.studytracker.model.UserSettings;

public class UserSettingsResponse {

    private Theme theme;
    private AccentColor accentColor;
    private FontSize fontSize;

    public UserSettingsResponse() {
    }

    public UserSettingsResponse(Theme theme, AccentColor accentColor, FontSize fontSize) {
        this.theme = theme;
        this.accentColor = accentColor;
        this.fontSize = fontSize;
    }

    public static UserSettingsResponse fromEntity(UserSettings entity) {
        return new UserSettingsResponse(entity.getTheme(), entity.getAccentColor(), entity.getFontSize());
    }

    public Theme getTheme() {
        return theme;
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
    }

    public AccentColor getAccentColor() {
        return accentColor;
    }

    public void setAccentColor(AccentColor accentColor) {
        this.accentColor = accentColor;
    }

    public FontSize getFontSize() {
        return fontSize;
    }

    public void setFontSize(FontSize fontSize) {
        this.fontSize = fontSize;
    }
}
