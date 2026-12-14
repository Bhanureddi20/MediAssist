
package com.mediassist.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.PatientRegistrationRequest;
import com.mediassist.dto.PatientResponse;
import com.mediassist.entity.Patient;
import com.mediassist.entity.User;
import com.mediassist.repository.PatientRepository;
import com.mediassist.repository.UserRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    public PatientService(
            PatientRepository patientRepository,
            UserRepository userRepository) {

        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
    }

    // Register Patient
    public PatientResponse registerPatient(
            PatientRegistrationRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (patientRepository.existsByUser(user)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Patient profile already exists");
        }

        Patient patient = new Patient();

        patient.setUser(user);
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setAddress(request.getAddress());

        Patient savedPatient = patientRepository.save(patient);

        return convertToResponse(savedPatient);
    }

    // Get Patient By ID
    public PatientResponse getPatientById(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        return convertToResponse(patient);
    }

    // Get All Patients
    public List<PatientResponse> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Patient Entity into Response DTO
    private PatientResponse convertToResponse(Patient patient) {

        PatientResponse response = new PatientResponse();

        response.setPatientId(patient.getPatientId());

        response.setFullName(
                patient.getUser().getFullName());

        response.setEmail(
                patient.getUser().getEmail());

        response.setPhone(
                patient.getUser().getPhone());

        response.setAddress(patient.getAddress());

        response.setBloodGroup(patient.getBloodGroup());

        response.setDateOfBirth(patient.getDateOfBirth());

        response.setGender(patient.getGender());

        return response;
    }
}
