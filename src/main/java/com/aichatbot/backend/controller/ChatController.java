package com.aichatbot.backend.controller;

import com.aichatbot.backend.dto.ChatRequest;
import com.aichatbot.backend.dto.ChatResponse;
import com.aichatbot.backend.service.GeminiAIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ChatController {

    private final GeminiAIService geminiAIService;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String reply = geminiAIService.getChatResponse(request.getMessage());

        return new ChatResponse(reply);
    }
}
