package com.mediassist.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalHistoryRegistrationRequest {

    private Long patientId;

    private String conditionName;

    private String description;

    private LocalDate diagnosisDate;
}