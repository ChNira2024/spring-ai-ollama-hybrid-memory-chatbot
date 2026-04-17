package com.springai.ollama.hybrid.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springai.ollama.hybrid.entity.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findByUserIdOrderByTimestampAsc(String userId);
}