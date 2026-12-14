
package com.mediassist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.PatientRegistrationRequest;
import com.mediassist.dto.PatientResponse;
import com.mediassist.dto.AppointmentResponse;
import com.mediassist.service.PatientService;
import com.mediassist.service.AppointmentService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    public PatientController(
            PatientService patientService,
            AppointmentService appointmentService) {

        this.patientService = patientService;
        this.appointmentService = appointmentService;
    }

    // Register Patient
    @PostMapping("/register")
    public PatientResponse registerPatient(
            @RequestBody PatientRegistrationRequest request) {

        return patientService.registerPatient(request);
    }

    // Get Patient By ID
    @GetMapping("/{id}")
    public PatientResponse getPatientById(@PathVariable Long id) {

        return patientService.getPatientById(id);
    }

    // Get All Patients
    @GetMapping
    public List<PatientResponse> getAllPatients() {

        return patientService.getAllPatients();
    }

    // Get Appointments By Patient ID
    @GetMapping("/{id}/appointments")
    public List<AppointmentResponse> getPatientAppointments(
            @PathVariable Long id) {

        return appointmentService.getAppointmentsByPatientId(id);
    }

    // Cancel Appointment
    @PutMapping("/appointments/{appointmentId}/cancel")
    public AppointmentResponse cancelAppointment(
            @PathVariable Long appointmentId) {

        return appointmentService.cancelAppointment(appointmentId);
    }
}
