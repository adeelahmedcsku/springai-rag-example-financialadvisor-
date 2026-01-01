package com.rag.example.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FinancialController {

    ChatClient chatClient;
    @Autowired
    public FinancialController(ChatClient.Builder chatClientBuilder, PgVectorStore pgVectorStore) {

        this.chatClient = chatClientBuilder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(pgVectorStore).build())
                .build();
    }

    @GetMapping("/financial-advisor")
    public String advisor(@RequestParam(value = "query", defaultValue = "How did the federal reserve's recent interest rate cut impact various asset classes according to the analysis.") String query) {

        return chatClient.prompt().user(query).call().content();

    }

}
