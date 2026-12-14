
package com.mediassist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.mediassist.dto.AIInteractionRequest;
import com.mediassist.dto.AIInteractionResponse;
import com.mediassist.service.AIInteractionService;

@RestController
@RequestMapping("/api/ai")
public class AIInteractionController {

    private final AIInteractionService aiInteractionService;

    public AIInteractionController(
            AIInteractionService aiInteractionService) {

        this.aiInteractionService = aiInteractionService;
    }

    // Generate AI response and save conversation
    @PostMapping("/interactions")
    public AIInteractionResponse saveInteraction(
            @RequestBody AIInteractionRequest request) {

        return aiInteractionService.saveInteraction(request);
    }

    // Get AI Conversation History
    @GetMapping("/interactions/patient/{patientId}")
    public List<AIInteractionResponse> getInteractionsByPatientId(
            @PathVariable Long patientId) {

        return aiInteractionService.getInteractionsByPatientId(patientId);
    }
}
