package com.anisha.ai_backend.controller;

import com.anisha.ai_backend.dto.*;
import com.anisha.ai_backend.service.ChatService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ChatController {

    private final
    ChatService service;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest req) {
        return new ChatResponse(service.ask(req.message()));
    }
}