
package com.mediassist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.MedicalReportUploadRequest;
import com.mediassist.dto.MedicalReportResponse;
import com.mediassist.service.MedicalReportService;

@RestController
@RequestMapping("/api/medical-reports")
public class MedicalReportController {

    private final MedicalReportService medicalReportService;

    public MedicalReportController(
            MedicalReportService medicalReportService) {
        this.medicalReportService = medicalReportService;
    }

    @PostMapping("/upload")
    public MedicalReportResponse saveMedicalReport(
            @RequestBody MedicalReportUploadRequest request) {

        return medicalReportService.saveMedicalReport(request);
    }

    @GetMapping("/patient/{patientId}")
    public List<MedicalReportResponse> getReportsByPatientId(
            @PathVariable Long patientId) {

        return medicalReportService.getReportsByPatientId(patientId);
    }
}
