package com.spring_AI_first_lesson.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class FirstAIController {

    ChatClient chatClient;

    public FirstAIController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping(value = "/askAI/{que}")
    public Flux<String> askAI(@PathVariable String que) {

        return chatClient
                .prompt()
//                .call()
                .system("""
                        You are a physician, 
                        so only give answers related to medicals, 
                        and avoid any other areas.
                        """)
                .user(que)
                .stream()
                .content();
    }
}
