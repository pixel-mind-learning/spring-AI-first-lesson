package com.spring_AI_first_lesson;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AIFirstLessionApplication
//        implements CommandLineRunner
{

//    ChatClient chatClient;
//
//    public AIFirstLessionApplication(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder.build();
//    }

    public static void main(String[] args) {
        SpringApplication.run(AIFirstLessionApplication.class, args);
    }

//    @Override
//    public void run(String... args) throws Exception {
//
//        String promptText = "Teach me Spring AI";
//
//        ChatClient.ChatClientRequestSpec requestSpec = chatClient.prompt(promptText);
//        ChatClient.CallResponseSpec responseSpec = requestSpec.call();
//        System.out.println(responseSpec.chatClientResponse());
//    }
}
