
package com.mediassist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.AppointmentRegistrationRequest;
import com.mediassist.dto.AppointmentResponse;
import com.mediassist.service.AppointmentService;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(
            AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Book Appointment
    @PostMapping("/book")
    public AppointmentResponse bookAppointment(
            @RequestBody AppointmentRegistrationRequest request) {

        return appointmentService.bookAppointment(request);
    }

    // Get Appointment By ID
    @GetMapping("/{id}")
    public AppointmentResponse getAppointmentById(
            @PathVariable Long id) {

        return appointmentService.getAppointmentById(id);
    }

    // Get All Appointments
    @GetMapping
    public List<AppointmentResponse> getAllAppointments() {

        return appointmentService.getAllAppointments();
    }
}
