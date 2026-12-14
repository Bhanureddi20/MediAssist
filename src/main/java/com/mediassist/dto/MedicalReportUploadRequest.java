package com.mediassist.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalReportUploadRequest {

    private Long patientId;

    private String reportName;

    private String reportType;
}