package com.rag.example;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RagExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(RagExampleApplication.class, args);
	}

//    ChatClient chatClient;
//    @Bean
//    public CommandLineRunner commandLineRunner(ChatClient.Builder chatClientBuilder) {
//
//        chatClient = chatClientBuilder.build();
//        return args -> {
//           String response=  chatClient.prompt("test").call().content();
//           System.out.println(response);
//        };
//    }
}
