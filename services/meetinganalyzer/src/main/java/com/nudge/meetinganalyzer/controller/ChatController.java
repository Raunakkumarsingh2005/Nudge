package com.nudge.meetinganalyzer.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;

    @Autowired
    public ChatController(ChatClient.Builder clientBuilder) {
        this.chatClient = clientBuilder.build();
    }

//    @GetMapping("/chat/gemini")
//    public String chatGemini(@RequestParam String message) {
//        return chatClient.prompt(message).call().content();
//    }

    @GetMapping("/chat/llama")
    public String chatLlama(@RequestParam String message) {
        return chatClient.prompt(message).call().content();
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
