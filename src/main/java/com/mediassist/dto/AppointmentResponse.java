
package com.mediassist.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppointmentResponse {

    private Long appointmentId;

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String status;

    private String reason;

    private String patientName;

    private String patientEmail;

    private String patientPhone;

    private String doctorName;

    private String specialization;
}
