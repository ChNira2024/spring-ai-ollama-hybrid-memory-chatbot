package com.springai.ollama.hybrid.entity;

import java.time.LocalDateTime;

import com.springai.ollama.hybrid.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "chat_message")
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    @Column(length = 5000)
    private String message;

    @Enumerated(EnumType.STRING)
    private Role role;

    private LocalDateTime timestamp;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public ChatMessage(Long id, String userId, String message, Role role, LocalDateTime timestamp) {
		super();
		this.id = id;
		this.userId = userId;
		this.message = message;
		this.role = role;
		this.timestamp = timestamp;
	}

	public ChatMessage() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "ChatMessage [id=" + id + ", userId=" + userId + ", message=" + message + ", role=" + role
				+ ", timestamp=" + timestamp + "]";
	}
    
    
}