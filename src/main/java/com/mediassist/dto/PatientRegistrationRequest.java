package com.mediassist.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientRegistrationRequest {

    private Long userId;

    private LocalDate dateOfBirth;

    private String gender;

    private String bloodGroup;

    private String address;
}