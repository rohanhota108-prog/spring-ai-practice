package com.example.spring_ai_demo_proj.controllers;

import com.example.spring_ai_demo_proj.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ChatController {
    private ChatClient ollamaChatClient;
    @Autowired
    private ChatService chatService;
    public ChatController(ChatClient ollamaChatClient) {
        this.ollamaChatClient=ollamaChatClient;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam(value="q",required = true) String q
    ){
        String result=chatService.chat(q);
        return ResponseEntity.ok(result);
    }
}
