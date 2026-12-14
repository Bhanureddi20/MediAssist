
package com.mediassist.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mediassist.dto.AIInteractionRequest;
import com.mediassist.dto.AIInteractionResponse;
import com.mediassist.entity.AIInteraction;
import com.mediassist.entity.Patient;
import com.mediassist.repository.AIInteractionRepository;
import com.mediassist.repository.PatientRepository;

@Service
public class AIInteractionService {

    private final AIInteractionRepository aiInteractionRepository;
    private final PatientRepository patientRepository;
    private final GeminiService geminiService;

    public AIInteractionService(
            AIInteractionRepository aiInteractionRepository,
            PatientRepository patientRepository,
            GeminiService geminiService) {

        this.aiInteractionRepository = aiInteractionRepository;
        this.patientRepository = patientRepository;
        this.geminiService = geminiService;
    }

    // Generate Gemini response and save AI conversation
    public AIInteractionResponse saveInteraction(
            AIInteractionRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        String aiResponse = geminiService.generateResponse(
                request.getUserQuery());

        AIInteraction interaction = new AIInteraction();

        interaction.setPatient(patient);
        interaction.setInteractionType(request.getInteractionType());
        interaction.setUserQuery(request.getUserQuery());
        interaction.setAiResponse(aiResponse);

        AIInteraction savedInteraction =
                aiInteractionRepository.save(interaction);

        return convertToResponse(savedInteraction);
    }

    // Get AI Conversation History
    public List<AIInteractionResponse> getInteractionsByPatientId(
            Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));

        return aiInteractionRepository.findByPatient(patient)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Entity to Response DTO
    private AIInteractionResponse convertToResponse(
            AIInteraction interaction) {

        AIInteractionResponse response = new AIInteractionResponse();

        response.setInteractionId(interaction.getInteractionId());
        response.setPatientId(interaction.getPatient().getPatientId());
        response.setQuestion(interaction.getUserQuery());
        response.setResponse(interaction.getAiResponse());
        response.setCreatedAt(interaction.getCreatedAt());

        return response;
    }
}
