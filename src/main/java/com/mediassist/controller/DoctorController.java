
package com.mediassist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.DoctorRegistrationRequest;
import com.mediassist.dto.DoctorResponse;
import com.mediassist.dto.AppointmentResponse;
import com.mediassist.service.DoctorService;
import com.mediassist.service.AppointmentService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;
    private final AppointmentService appointmentService;

    public DoctorController(
            DoctorService doctorService,
            AppointmentService appointmentService) {

        this.doctorService = doctorService;
        this.appointmentService = appointmentService;
    }

    // Register Doctor
    @PostMapping("/register")
    public DoctorResponse registerDoctor(
            @RequestBody DoctorRegistrationRequest request) {

        return doctorService.registerDoctor(request);
    }

    // Get Doctor By ID
    @GetMapping("/{id}")
    public DoctorResponse getDoctorById(@PathVariable Long id) {

        return doctorService.getDoctorById(id);
    }

    // Get All Doctors
    @GetMapping
    public List<DoctorResponse> getAllDoctors() {

        return doctorService.getAllDoctors();
    }

    // Get Appointments By Doctor ID
    @GetMapping("/{id}/appointments")
    public List<AppointmentResponse> getDoctorAppointments(
            @PathVariable Long id) {

        return appointmentService.getAppointmentsByDoctorId(id);
    }

    // Update Appointment Status
    @PutMapping("/appointments/{appointmentId}/status")
    public AppointmentResponse updateAppointmentStatus(
            @PathVariable Long appointmentId,
            @RequestParam String status) {

        return appointmentService.updateAppointmentStatus(
                appointmentId, status.toUpperCase());
    }
}
