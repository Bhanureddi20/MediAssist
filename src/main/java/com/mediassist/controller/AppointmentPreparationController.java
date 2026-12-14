package com.mediassist.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mediassist.service.AppointmentPreparationService;

@RestController
@RequestMapping("/api/ai")
public class AppointmentPreparationController {

    private final AppointmentPreparationService preparationService;

    public AppointmentPreparationController(
            AppointmentPreparationService preparationService) {

        this.preparationService = preparationService;
    }

    @GetMapping("/appointment-preparation/{appointmentId}")
    public Map<String, String> getPreparationSuggestions(
            @PathVariable Long appointmentId) {

        String suggestions = preparationService
                .generatePreparationSuggestions(appointmentId);

        return Map.of("suggestions", suggestions);
    }
}
