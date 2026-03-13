package com.aichatbot.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GeminiAIService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getChatResponse(String userMessage) {

        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();

        Map<String, Object> messagePart = Map.of(
                "text", userMessage
        );

        Map<String, Object> content = Map.of(
                "parts", List.of(messagePart)
        );

        body.put("contents", List.of(content));

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        try {

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(url, request, Map.class);

            System.out.println("===== GEMINI RESPONSE =====");
            System.out.println(response.getBody());

            if (response.getBody() == null) {
                return "⚠️ Empty response from Gemini";
            }

            List candidates = (List) response.getBody().get("candidates");

            if (candidates == null || candidates.isEmpty()) {
                return "⚠️ No candidates returned";
            }

            Map candidate = (Map) candidates.get(0);
            Map contentMap = (Map) candidate.get("content");
            List parts = (List) contentMap.get("parts");
            Map part = (Map) parts.get(0);

            return part.get("text").toString();

        } catch (Exception e) {

            e.printStackTrace();
            return "⚠️ Gemini API Error: " + e.getMessage();
        }
    }
}