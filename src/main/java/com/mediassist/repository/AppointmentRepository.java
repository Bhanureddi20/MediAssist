
package com.mediassist.repository;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mediassist.entity.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    // Find appointments by Doctor ID
    List<Appointment> findByDoctor_DoctorId(Long doctorId);

    // Find appointments by Patient ID
    List<Appointment> findByPatient_PatientId(Long patientId);

    // Check whether the doctor already has an appointment
    boolean existsByDoctor_DoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
            Long doctorId,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            String status);
}
