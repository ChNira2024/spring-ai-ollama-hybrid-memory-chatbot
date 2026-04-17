package com.springai.ollama.hybrid.service;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springai.ollama.hybrid.enums.Role;
import com.springai.ollama.hybrid.exception.ChatException;

@Service
public class ChatService {

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private IHybridChatMemory memoryService;

    public String chat(String userId, String message) {

        try {
            List<String> history = memoryService.getMessages(userId);

            String fullPrompt = String.join("\n", history)
                    + "\nUSER: " + message;

            String response = chatClient.prompt()
                    .user(fullPrompt)
                    .call()
                    .content();

            memoryService.saveMessage(userId, message, Role.USER);
            memoryService.saveMessage(userId, response, Role.ASSISTANT);

            return response;

        } catch (Exception e) {
            e.printStackTrace();
            throw new ChatException("AI processing failed: " + e.getMessage(), e);
        }
    }
}