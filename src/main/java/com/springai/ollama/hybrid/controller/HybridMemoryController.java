package com.springai.ollama.hybrid.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springai.ollama.hybrid.service.ChatService;

@RestController
@RequestMapping("/hybridmemory")
public class HybridMemoryController {

    private final ChatService chatService;

    public HybridMemoryController(ChatService chatService) {
        this.chatService = chatService;
    }
    
    @GetMapping("/store/redis-db")
    public String chat(@RequestParam(value="userId") String userId,
                       @RequestParam(value="message") String message) {

        return chatService.chat(userId, message);
    }
    
    
}