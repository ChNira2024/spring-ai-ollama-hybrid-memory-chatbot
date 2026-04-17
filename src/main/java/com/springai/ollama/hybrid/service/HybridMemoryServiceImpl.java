package com.springai.ollama.hybrid.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.springai.ollama.hybrid.entity.ChatMessage;
import com.springai.ollama.hybrid.enums.Role;
import com.springai.ollama.hybrid.exception.ChatException;
import com.springai.ollama.hybrid.repo.ChatMessageRepository;

@Service
public class HybridMemoryServiceImpl implements IHybridChatMemory{

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private ChatMessageRepository repository;

    private static final String PREFIX = "chat:";

    public List<String> getMessages(String userId) {

        try {
            String key = PREFIX + userId;

            List<String> messages =
                    (List<String>) redisTemplate.opsForValue().get(key);

            if (messages != null) {
                return messages;
            }

            List<ChatMessage> dbMessages =
                    repository.findByUserIdOrderByTimestampAsc(userId);

          
            List<String> history = dbMessages.stream()
            		.map(msg -> msg.getRole() + ": " + msg.getMessage())
                    .collect(Collectors.toList()); // ✅ mutable

            redisTemplate.opsForValue().set(key, history);

            return history;

        } catch (Exception e) {
            throw new ChatException("Failed to fetch chat history", e);
        }
    }

    public void saveMessage(String userId, String message, Role role) {

        try {
            String key = PREFIX + userId;

            ChatMessage chat = new ChatMessage();
            chat.setUserId(userId);
            chat.setMessage(message);
            chat.setRole(role);
            chat.setTimestamp(LocalDateTime.now());

            repository.save(chat);

            // 🔥 IMPORTANT FIX
            List<String> messages = new ArrayList<>(getMessages(userId));
            messages.add(role + ": " + message);

            redisTemplate.opsForValue().set(key, messages);

            // 🔥 ADD HERE (VERY IMPORTANT)
            //redisTemplate.expire(key, 10, TimeUnit.MINUTES);

        } catch (Exception e) {
            e.printStackTrace(); // 👈 keep for debug
            throw new ChatException("Failed to save message", e);
        }
      }

}
