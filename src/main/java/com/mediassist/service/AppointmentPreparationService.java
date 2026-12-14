
package com.mediassist.service;

import org.springframework.stereotype.Service;

import com.mediassist.entity.Appointment;
import com.mediassist.repository.AppointmentRepository;

@Service
public class AppointmentPreparationService {

    private final AppointmentRepository appointmentRepository;
    private final GeminiService geminiService;

    public AppointmentPreparationService(
            AppointmentRepository appointmentRepository,
            GeminiService geminiService) {

        this.appointmentRepository = appointmentRepository;
        this.geminiService = geminiService;
    }

    public String generatePreparationSuggestions(Long appointmentId) {

        Appointment appointment = appointmentRepository
                .findById(appointmentId)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found"));

        String patientName = appointment.getPatient()
                .getUser().getFullName();

        String doctorName = appointment.getDoctor()
                .getUser().getFullName();

        String specialization = appointment.getDoctor()
                .getSpecialization();

        String prompt = """
                You are a healthcare appointment preparation assistant.

                Generate helpful preparation suggestions for the patient.

                Appointment Details:

                Patient Name: %s
                Doctor Name: %s
                Doctor Specialization: %s
                Appointment Date: %s
                Appointment Time: %s
                Reason for Appointment: %s

                Provide:

                1. Important questions the patient can ask the doctor.
                2. Medical reports and documents to carry.
                3. Symptoms or concerns the patient should discuss.
                4. General appointment preparation reminders.

                Safety Instructions:
                - Do not diagnose diseases.
                - Do not prescribe medicines.
                - Do not recommend stopping existing medication.
                - Do not invent patient medical information.
                - Recommend following the doctor's specific instructions.
                - Do not suggest fasting unless instructed by the doctor.
                """.formatted(
                    patientName,
                    doctorName,
                    specialization,
                    appointment.getAppointmentDate(),
                    appointment.getAppointmentTime(),
                    appointment.getReason()
                );

        return geminiService.generateResponse(prompt);
    }
    
    
}
