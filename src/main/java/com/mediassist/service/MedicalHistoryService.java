
package com.mediassist.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.MedicalHistoryRegistrationRequest;
import com.mediassist.dto.MedicalHistoryResponse;
import com.mediassist.entity.MedicalHistory;
import com.mediassist.entity.Patient;
import com.mediassist.repository.MedicalHistoryRepository;
import com.mediassist.repository.PatientRepository;

@Service
public class MedicalHistoryService {

    private final MedicalHistoryRepository medicalHistoryRepository;
    private final PatientRepository patientRepository;

    public MedicalHistoryService(
            MedicalHistoryRepository medicalHistoryRepository,
            PatientRepository patientRepository) {

        this.medicalHistoryRepository = medicalHistoryRepository;
        this.patientRepository = patientRepository;
    }

    // Add Medical History
    public MedicalHistoryResponse addMedicalHistory(
            MedicalHistoryRegistrationRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        MedicalHistory history = new MedicalHistory();

        history.setPatient(patient);
        history.setConditionName(request.getConditionName());
        history.setDescription(request.getDescription());
        history.setDiagnosisDate(request.getDiagnosisDate());

        MedicalHistory savedHistory =
                medicalHistoryRepository.save(history);

        return convertToResponse(savedHistory);
    }

    // Get Medical History By Patient ID
    public List<MedicalHistoryResponse> getMedicalHistoryByPatientId(
            Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        return medicalHistoryRepository.findByPatient(patient)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Entity into Response DTO
    private MedicalHistoryResponse convertToResponse(
            MedicalHistory history) {

        MedicalHistoryResponse response = new MedicalHistoryResponse();

        response.setHistoryId(history.getHistoryId());
        response.setPatientId(history.getPatient().getPatientId());
        response.setConditionName(history.getConditionName());
        response.setDescription(history.getDescription());
        response.setDiagnosisDate(history.getDiagnosisDate());

        return response;
    }
}
