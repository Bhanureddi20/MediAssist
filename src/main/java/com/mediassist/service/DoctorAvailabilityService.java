package com.mediassist.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.DoctorAvailabilityResponse;
import com.mediassist.entity.Doctor;
import com.mediassist.entity.DoctorAvailability;
import com.mediassist.repository.DoctorAvailabilityRepository;
import com.mediassist.repository.DoctorRepository;

@Service
public class DoctorAvailabilityService {

    private final DoctorAvailabilityRepository availabilityRepository;
    private final DoctorRepository doctorRepository;

    public DoctorAvailabilityService(
            DoctorAvailabilityRepository availabilityRepository,
            DoctorRepository doctorRepository) {
        this.availabilityRepository = availabilityRepository;
        this.doctorRepository = doctorRepository;
    }

    public DoctorAvailabilityResponse addAvailability(
            Long doctorId, DoctorAvailability availability) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found"));

        if (availability.getAvailableDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Availability date cannot be in the past");
        }

        if (!availability.getEndTime().isAfter(availability.getStartTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End time must be after start time");
        }

        if (availability.getSlotDurationMinutes() == null
                || availability.getSlotDurationMinutes() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Slot duration must be greater than zero");
        }

        availability.setDoctor(doctor);
        availability.setAvailable(true);

        DoctorAvailability saved =
                availabilityRepository.save(availability);

        return convertToResponse(saved);
    }

    public List<DoctorAvailabilityResponse> getDoctorAvailability(
            Long doctorId) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Doctor not found");
        }

        return availabilityRepository.findByDoctor_DoctorId(doctorId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<DoctorAvailabilityResponse> getAvailabilityByDate(
            Long doctorId, LocalDate date) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Doctor not found");
        }

        return availabilityRepository
                .findByDoctor_DoctorIdAndAvailableDate(doctorId, date)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private DoctorAvailabilityResponse convertToResponse(
            DoctorAvailability availability) {

        DoctorAvailabilityResponse response =
                new DoctorAvailabilityResponse();

        response.setAvailabilityId(availability.getAvailabilityId());
        response.setDoctorId(availability.getDoctor().getDoctorId());
        response.setDoctorName(
                availability.getDoctor().getUser().getFullName());
        response.setSpecialization(
                availability.getDoctor().getSpecialization());
        response.setAvailableDate(availability.getAvailableDate());
        response.setStartTime(availability.getStartTime());
        response.setEndTime(availability.getEndTime());
        response.setSlotDurationMinutes(
                availability.getSlotDurationMinutes());
        response.setAvailable(availability.isAvailable());

        return response;
    }
}
