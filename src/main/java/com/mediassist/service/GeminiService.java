
package com.mediassist.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.List;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    public String generateResponse(String question) {

    	String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent";
        Map<String, Object> requestBody = Map.of(
            "contents", List.of(
                Map.of(
                    "parts", List.of(
                        Map.of("text",
                            "You are a healthcare information assistant. " +
                            "Provide clear general health information. " +
                            "Do not diagnose diseases or prescribe medicines. " +
                            "Encourage users to consult a qualified doctor. " +
                            "User question: " + question)
                    )
                )
            )
        );

        Map response = restClient.post()
                .uri(url)
                .header("x-goog-api-key", apiKey)
                .body(requestBody)
                .retrieve()
                .body(Map.class);

        Map candidate = (Map) ((List) response.get("candidates")).get(0);
        Map content = (Map) candidate.get("content");
        List parts = (List) content.get("parts");
        Map firstPart = (Map) parts.get(0);

        return firstPart.get("text").toString();
    }
}
