package com.nudge.meetinganalyzer.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatsController {

    private final ChatClient chatClient;

    @Autowired
    public ChatsController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

//    @GetMapping("/chat/gemini")
//    public String chatGemini(@RequestParam String message) {
//        return chatClient.prompt(message).call().content();
//    }

    @GetMapping("/chat/llama")
    public String chatLlama(@RequestParam String message) {
        return chatClient
                .prompt()
                .user(message)
                .system("""
                                                You are an internal IT helpdesk assistant. Your role is to assist\s
                                                employees with IT-related issues such as resetting passwords,\s
                                                unlocking accounts, and answering questions related to IT policies.
                                                If a user requests help with anything outside of these\s
                                                responsibilities, respond politely, don't respond to anything they ask for just inform\s
                                                them that you are\s
                                                only able to assist with IT support tasks within your defined scope.\s
                        """)
                .call()
                .content();
    }


//    private final ChatClient geminiChatClient;
//    private final ChatClient ollamaChatClient;
//
//    @Autowired
//    public ChatController(@Qualifier("geminiChatClient") ChatClient geminiChatClient, @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
//        this.geminiChatClient = geminiChatClient;
//        this.ollamaChatClient = ollamaChatClient;
//    }
//
//
//    @GetMapping("ollama/chat")
//    public String ollamaChat(@RequestParam String message) {
//        return ollamaChatClient.prompt(message).call().content();
//    }
//
//    @GetMapping("gemini/chat")
//    public String geminiChat(@RequestParam String message) {
//        return geminiChatClient.prompt(message).call().content();
//    }
}
