package com.studytracker.dto;

import com.studytracker.enums.FontSize;
import jakarta.validation.constraints.NotNull;

public class UpdateFontSizeRequest {

    @NotNull(message = "Font size cannot be null")
    private FontSize fontSize;

    public UpdateFontSizeRequest() {
    }

    public UpdateFontSizeRequest(FontSize fontSize) {
        this.fontSize = fontSize;
    }

    public FontSize getFontSize() {
        return fontSize;
    }

    public void setFontSize(FontSize fontSize) {
        this.fontSize = fontSize;
    }
}
