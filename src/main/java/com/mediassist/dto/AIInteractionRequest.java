package com.mediassist.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AIInteractionRequest {

    private Long patientId;

    private String interactionType;

    private String userQuery;
}