package com.david.library_docker.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.openai.OpenAiChatOptions;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatModel chatModel) {

        // Creamos las opciones manualmente, mejor que en properties
        var options = OpenAiChatOptions.builder()
                .model("llama-3.1-8b-instant")
                .maxTokens(500)
                .temperature(0.2)
                .build();



        return ChatClient.builder(chatModel)
                .defaultOptions(options)
                .build();
    }
}
