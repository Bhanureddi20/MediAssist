
package com.mediassist.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.DoctorRegistrationRequest;
import com.mediassist.dto.DoctorResponse;
import com.mediassist.entity.Doctor;
import com.mediassist.entity.User;
import com.mediassist.repository.DoctorRepository;
import com.mediassist.repository.UserRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public DoctorService(
            DoctorRepository doctorRepository,
            UserRepository userRepository) {

        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    // Register Doctor
    public DoctorResponse registerDoctor(
            DoctorRegistrationRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (doctorRepository.existsByUser(user)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Doctor profile already exists");
        }

        if (!"DOCTOR".equalsIgnoreCase(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "User is not registered as a doctor");
        }

        Doctor doctor = new Doctor();

        doctor.setUser(user);
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setConsultationFee(request.getConsultationFee());

        Doctor savedDoctor = doctorRepository.save(doctor);

        return convertToResponse(savedDoctor);
    }

    // Get Doctor By ID
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found"));

        return convertToResponse(doctor);
    }

    // Get All Doctors
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Doctor Entity into Response DTO
    private DoctorResponse convertToResponse(Doctor doctor) {

        DoctorResponse response = new DoctorResponse();

        response.setDoctorId(doctor.getDoctorId());

        response.setFullName(
                doctor.getUser().getFullName());

        response.setEmail(
                doctor.getUser().getEmail());

        response.setPhone(
                doctor.getUser().getPhone());

        response.setSpecialization(
                doctor.getSpecialization());

        response.setQualification(
                doctor.getQualification());

        response.setExperienceYears(
                doctor.getExperienceYears());

        response.setConsultationFee(
                doctor.getConsultationFee());

        return response;
    }
}
