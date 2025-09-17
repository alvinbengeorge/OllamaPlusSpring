package com.example.chatbot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatBotRouter {
    
    @Autowired
    private ChatBotRepository repository;

    @Autowired
    private OllamaChatModel chat;

    @GetMapping("/history")
    public List<ChatBotDatabase> getHistory() {
        return repository.findAll();
    }

    @GetMapping("/generate")
    public HashMap<String, String> generate(@RequestParam String prompt) {
        HashMap<String, String> output = new HashMap<>();
        output.put("Response", chat.call(prompt));
        return output;
    }

    @PostMapping("/chat")
    public HashMap<String, String> chat(@RequestBody ChatRequestBody body) {
        List<Message> message = new ArrayList<>();
        List<ChatBotDatabase> stored_messages = repository.findAll();
        for (ChatBotDatabase m : stored_messages) {
            message.add(m.user.equals("user") ? new UserMessage(m.chat) : new AssistantMessage(m.chat));
        }
        System.out.println(body.chat);
        message.add(new UserMessage(body.chat));   
        Prompt prompt = new Prompt(message);
        String output = chat.call(prompt).getResult().getOutput().getText();
        repository.save(new ChatBotDatabase("user", body.chat));
        repository.save(new ChatBotDatabase("bot", output));
        HashMap<String, String> response = new HashMap<>();
        response.put("Response", output);
        return response;

    }

}
