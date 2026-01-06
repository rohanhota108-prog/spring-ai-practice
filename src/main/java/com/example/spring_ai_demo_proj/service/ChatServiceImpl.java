package com.example.spring_ai_demo_proj.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService {
    private ChatClient chatClient;
    public ChatServiceImpl(ChatClient.Builder chatClient){
        this.chatClient=chatClient.build();
    }
    @Override
    public String chat(String query) {
        String prompt="Hi bro!tell me about virat kohli";

        String content=chatClient.prompt()
                .user(prompt)
                .system("As an expert in cricket.")
                .call()
                .content();
        return content;
    }

}
