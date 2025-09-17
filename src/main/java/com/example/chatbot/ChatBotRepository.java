package com.example.chatbot;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatBotRepository extends JpaRepository<ChatBotDatabase, Long> {}
