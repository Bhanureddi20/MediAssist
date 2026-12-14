
package com.mediassist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.MedicalHistoryRegistrationRequest;
import com.mediassist.dto.MedicalHistoryResponse;
import com.mediassist.service.MedicalHistoryService;

@RestController
@RequestMapping("/api/medical-history")
public class MedicalHistoryController {

    private final MedicalHistoryService medicalHistoryService;

    public MedicalHistoryController(
            MedicalHistoryService medicalHistoryService) {

        this.medicalHistoryService = medicalHistoryService;
    }

    // Add Medical History
    @PostMapping("/add")
    public MedicalHistoryResponse addMedicalHistory(
            @RequestBody MedicalHistoryRegistrationRequest request) {

        return medicalHistoryService.addMedicalHistory(request);
    }

    // Get Medical History By Patient ID
    @GetMapping("/patient/{patientId}")
    public List<MedicalHistoryResponse> getMedicalHistoryByPatientId(
            @PathVariable Long patientId) {

        return medicalHistoryService.getMedicalHistoryByPatientId(patientId);
    }
}
