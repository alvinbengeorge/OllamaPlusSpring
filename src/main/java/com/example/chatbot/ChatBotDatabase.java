package com.example.chatbot;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="history")
public class ChatBotDatabase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;

    @Column(nullable = false)
    public String user;

    @Column(nullable = false, length=3000)
    public String chat;

    public ChatBotDatabase() {}

    public ChatBotDatabase(String user, String chat) {
        this.user = user;
        this.chat = chat;
    }
    
}
