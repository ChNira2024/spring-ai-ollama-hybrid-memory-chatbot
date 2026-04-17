package com.springai.ollama.hybrid.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.springai.ollama.hybrid.advisor.SafeGuardAdvisor;
import com.springai.ollama.hybrid.advisor.TokenPrintAdvisor;

@Configuration 
public class OllamaConfig {

	    @Bean
	    public ChatClient chatClient(ChatClient.Builder builder) {

	        return builder
	                .defaultAdvisors(
	                        new TokenPrintAdvisor(),
	                        new SimpleLoggerAdvisor(),
	                        new SafeGuardAdvisor()
	                )
	                .defaultSystem("You are a helpful coding assistant.")
	                .defaultOptions(
	                        OllamaChatOptions.builder()
	                                .model("llama3.2:3b")
	                                .temperature(0.3)
	                                .build()
	                )
	                .build();
	    }
	}

