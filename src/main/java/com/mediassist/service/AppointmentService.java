package com.mediassist.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.AppointmentRegistrationRequest;
import com.mediassist.dto.AppointmentResponse;
import com.mediassist.entity.Appointment;
import com.mediassist.entity.Doctor;
import com.mediassist.entity.DoctorAvailability;
import com.mediassist.entity.Patient;
import com.mediassist.repository.AppointmentRepository;
import com.mediassist.repository.DoctorAvailabilityRepository;
import com.mediassist.repository.DoctorRepository;
import com.mediassist.repository.PatientRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final DoctorAvailabilityRepository availabilityRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository,
            DoctorAvailabilityRepository availabilityRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.availabilityRepository = availabilityRepository;
    }

    // Book Appointment
    public AppointmentResponse bookAppointment(
            AppointmentRegistrationRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found"));

        if (request.getAppointmentDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Appointment date cannot be in the past");
        }

        if (request.getAppointmentDate().isEqual(LocalDate.now())
                && !request.getAppointmentTime().isAfter(LocalTime.now())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Appointment time must be in the future");
        }

        List<DoctorAvailability> availabilities =
                availabilityRepository
                .findByDoctor_DoctorIdAndAvailableDate(
                        doctor.getDoctorId(),
                        request.getAppointmentDate());

        boolean validSlot = availabilities.stream().anyMatch(availability -> {

            if (!availability.isAvailable()
                    || availability.getSlotDurationMinutes() == null
                    || availability.getSlotDurationMinutes() <= 0) {
                return false;
            }

            LocalTime start = availability.getStartTime();
            LocalTime end = availability.getEndTime();
            LocalTime requestedTime = request.getAppointmentTime();

            if (requestedTime.isBefore(start)
                    || !requestedTime.isBefore(end)
                    || requestedTime.getSecond() != 0
                    || requestedTime.getNano() != 0) {
                return false;
            }

            long minutesFromStart =
                    java.time.Duration.between(start, requestedTime).toMinutes();

            return minutesFromStart % availability.getSlotDurationMinutes() == 0
                    && !requestedTime.plusMinutes(
                            availability.getSlotDurationMinutes()).isAfter(end);
        });

        if (!validSlot) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Doctor is not available at the requested time slot");
        }

        boolean alreadyBooked =
                appointmentRepository
                .existsByDoctor_DoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                        doctor.getDoctorId(),
                        request.getAppointmentDate(),
                        request.getAppointmentTime(),
                        "CANCELLED");

        if (alreadyBooked) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Doctor already has an appointment at this date and time");
        }

        Appointment appointment = new Appointment();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setStatus("PENDING");

        Appointment savedAppointment =
                appointmentRepository.save(appointment);

        return convertToResponse(savedAppointment);
    }

    // Get Appointment By ID
    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = findAppointmentEntityById(id);
        return convertToResponse(appointment);
    }

    // Find Appointment Entity By ID
    private Appointment findAppointmentEntityById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Appointment not found"));
    }

    // Get All Appointments
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Appointments By Doctor ID
    public List<AppointmentResponse> getAppointmentsByDoctorId(
            Long doctorId) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Doctor not found");
        }

        return appointmentRepository.findByDoctor_DoctorId(doctorId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Appointments By Patient ID
    public List<AppointmentResponse> getAppointmentsByPatientId(
            Long patientId) {

        if (!patientRepository.existsById(patientId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Patient not found");
        }

        return appointmentRepository.findByPatient_PatientId(patientId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Update Appointment Status
    public AppointmentResponse updateAppointmentStatus(
            Long appointmentId, String status) {

        Appointment appointment = findAppointmentEntityById(appointmentId);

        if (!"ACCEPTED".equals(status)
                && !"REJECTED".equals(status)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be ACCEPTED or REJECTED");
        }

        appointment.setStatus(status);

        Appointment updatedAppointment =
                appointmentRepository.save(appointment);

        return convertToResponse(updatedAppointment);
    }

    // Cancel Appointment
    public AppointmentResponse cancelAppointment(Long appointmentId) {

        Appointment appointment = findAppointmentEntityById(appointmentId);

        if (!"PENDING".equals(appointment.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only pending appointments can be cancelled");
        }

        appointment.setStatus("CANCELLED");

        Appointment cancelledAppointment =
                appointmentRepository.save(appointment);

        return convertToResponse(cancelledAppointment);
    }

    // Convert Appointment Entity into Response DTO
    private AppointmentResponse convertToResponse(
            Appointment appointment) {

        AppointmentResponse response = new AppointmentResponse();

        response.setAppointmentId(appointment.getAppointmentId());
        response.setAppointmentDate(appointment.getAppointmentDate());
        response.setAppointmentTime(appointment.getAppointmentTime());
        response.setStatus(appointment.getStatus());
        response.setReason(appointment.getReason());

        response.setPatientName(
                appointment.getPatient().getUser().getFullName());

        response.setPatientEmail(
                appointment.getPatient().getUser().getEmail());

        response.setPatientPhone(
                appointment.getPatient().getUser().getPhone());

        response.setDoctorName(
                appointment.getDoctor().getUser().getFullName());

        response.setSpecialization(
                appointment.getDoctor().getSpecialization());

        return response;
    }
}
