package com.studytracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        return ResponseEntity.ok(Map.of(
                "application", "Study Tracker API",
                "version", "1.0.0",
                "status", "Running",
                "endpoints", Map.of(
                        "activities", "/api/activities",
                        "dashboard", "/api/dashboard/today",
                        "h2Console", "/h2-console"
                )
        ));
    }
}
