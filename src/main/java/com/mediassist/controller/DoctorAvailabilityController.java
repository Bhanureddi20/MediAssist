
package com.mediassist.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.DoctorAvailabilityResponse;
import com.mediassist.entity.DoctorAvailability;
import com.mediassist.service.DoctorAvailabilityService;

@RestController
@RequestMapping("/api/doctor-availability")
public class DoctorAvailabilityController {

    private final DoctorAvailabilityService availabilityService;

    public DoctorAvailabilityController(
            DoctorAvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @PostMapping("/{doctorId}")
    public DoctorAvailabilityResponse addAvailability(
            @PathVariable Long doctorId,
            @RequestBody DoctorAvailability availability) {
        return availabilityService.addAvailability(
                doctorId, availability);
    }

    @GetMapping("/{doctorId}")
    public List<DoctorAvailabilityResponse> getDoctorAvailability(
            @PathVariable Long doctorId) {
        return availabilityService.getDoctorAvailability(doctorId);
    }

    @GetMapping("/{doctorId}/date")
    public List<DoctorAvailabilityResponse> getAvailabilityByDate(
            @PathVariable Long doctorId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return availabilityService.getAvailabilityByDate(doctorId, date);
    }
}
