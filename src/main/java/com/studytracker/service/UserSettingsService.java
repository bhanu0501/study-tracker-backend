package com.studytracker.service;

import com.studytracker.dto.UserSettingsResponse;
import com.studytracker.enums.AccentColor;
import com.studytracker.enums.FontSize;
import com.studytracker.enums.Theme;
import com.studytracker.model.UserSettings;
import com.studytracker.repository.UserSettingsRepository;
import org.springframework.stereotype.Service;

@Service
public class UserSettingsService {

    private final UserSettingsRepository userSettingsRepository;

    public UserSettingsService(UserSettingsRepository userSettingsRepository) {
        this.userSettingsRepository = userSettingsRepository;
    }

    private UserSettings getOrCreateSettings() {
        return userSettingsRepository.findFirstByOrderByIdAsc()
                .orElseGet(() -> {
                    UserSettings defaultSettings = new UserSettings(Theme.SYSTEM, AccentColor.BLUE, FontSize.MEDIUM);
                    return userSettingsRepository.save(defaultSettings);
                });
    }

    public UserSettingsResponse getSettings() {
        UserSettings settings = getOrCreateSettings();
        return UserSettingsResponse.fromEntity(settings);
    }

    public UserSettingsResponse updateTheme(Theme theme) {
        UserSettings settings = getOrCreateSettings();
        settings.setTheme(theme);
        UserSettings updated = userSettingsRepository.save(settings);
        return UserSettingsResponse.fromEntity(updated);
    }

    public UserSettingsResponse updateAccentColor(AccentColor accentColor) {
        UserSettings settings = getOrCreateSettings();
        settings.setAccentColor(accentColor);
        UserSettings updated = userSettingsRepository.save(settings);
        return UserSettingsResponse.fromEntity(updated);
    }

    public UserSettingsResponse updateFontSize(FontSize fontSize) {
        UserSettings settings = getOrCreateSettings();
        settings.setFontSize(fontSize);
        UserSettings updated = userSettingsRepository.save(settings);
        return UserSettingsResponse.fromEntity(updated);
    }
}
