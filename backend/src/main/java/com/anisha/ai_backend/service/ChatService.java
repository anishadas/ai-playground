package com.anisha.ai_backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ChatService {

    private final ChatModel chatModel;

    public ChatService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String ask(String message) {

        long start = System.currentTimeMillis();
        String prompt = """
Answer in 2-3 concise sentences.

Question:
%s
""".formatted(message);

        String response =
                chatModel.call(prompt);

        long end = System.currentTimeMillis();

        System.out.println(
                "AI call took: "
                        + (end - start)
                        + " ms"
        );
        return response;
    }
}