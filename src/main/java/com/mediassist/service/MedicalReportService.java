
package com.mediassist.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.MedicalReportResponse;
import com.mediassist.dto.MedicalReportUploadRequest;
import com.mediassist.entity.MedicalReport;
import com.mediassist.entity.Patient;
import com.mediassist.repository.MedicalReportRepository;
import com.mediassist.repository.PatientRepository;

@Service
public class MedicalReportService {

    private final MedicalReportRepository medicalReportRepository;
    private final PatientRepository patientRepository;

    public MedicalReportService(
            MedicalReportRepository medicalReportRepository,
            PatientRepository patientRepository) {

        this.medicalReportRepository = medicalReportRepository;
        this.patientRepository = patientRepository;
    }

    // Save Medical Report Details
    public MedicalReportResponse saveMedicalReport(
            MedicalReportUploadRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        MedicalReport report = new MedicalReport();

        report.setPatient(patient);
        report.setReportName(request.getReportName());
        report.setReportType(request.getReportType());

        MedicalReport savedReport = medicalReportRepository.save(report);

        return convertToResponse(savedReport);
    }

    // Get Medical Reports By Patient ID
    public List<MedicalReportResponse> getReportsByPatientId(Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        return medicalReportRepository.findByPatient(patient)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Entity to Response DTO
    private MedicalReportResponse convertToResponse(MedicalReport report) {

        MedicalReportResponse response = new MedicalReportResponse();

        response.setReportId(report.getReportId());
        response.setPatientId(report.getPatient().getPatientId());
        response.setReportName(report.getReportName());
        response.setFilePath(report.getFilePath());
        response.setReportType(report.getReportType());
        response.setUploadedAt(report.getUploadedAt());

        return response;
    }
}
