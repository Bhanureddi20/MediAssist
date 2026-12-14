
package com.mediassist.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorRegistrationRequest {

    private Long userId;

    private String specialization;

    private String qualification;

    private Integer experienceYears;

    private BigDecimal consultationFee;
}
