package com.studytracker.controller;

import com.studytracker.dto.UpdateAccentColorRequest;
import com.studytracker.dto.UpdateFontSizeRequest;
import com.studytracker.dto.UpdateThemeRequest;
import com.studytracker.dto.UserSettingsResponse;
import com.studytracker.service.UserSettingsService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/settings")
public class UserSettingsController {

    private final UserSettingsService userSettingsService;

    public UserSettingsController(UserSettingsService userSettingsService) {
        this.userSettingsService = userSettingsService;
    }

    @GetMapping
    public ResponseEntity<UserSettingsResponse> getSettings() {
        return ResponseEntity.ok(userSettingsService.getSettings());
    }

    @PutMapping("/theme")
    public ResponseEntity<UserSettingsResponse> updateTheme(@Valid @RequestBody UpdateThemeRequest request) {
        return ResponseEntity.ok(userSettingsService.updateTheme(request.getTheme()));
    }

    @PutMapping("/accent")
    public ResponseEntity<UserSettingsResponse> updateAccentColor(@Valid @RequestBody UpdateAccentColorRequest request) {
        return ResponseEntity.ok(userSettingsService.updateAccentColor(request.getAccentColor()));
    }

    @PutMapping("/font-size")
    public ResponseEntity<UserSettingsResponse> updateFontSize(@Valid @RequestBody UpdateFontSizeRequest request) {
        return ResponseEntity.ok(userSettingsService.updateFontSize(request.getFontSize()));
    }
}
