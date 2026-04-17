package com.springai.ollama.hybrid.service;

import java.util.List;

import com.springai.ollama.hybrid.enums.Role;

public interface IHybridChatMemory {
	
	public List<String> getMessages(String userId);
	public void saveMessage(String userId, String message, Role role);

}
