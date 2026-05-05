package com.ai.Spring_ai.AiConfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;

@Configuration
public class ChatModalConfig {


//    @Bean(name = "openAiChatClient")
//    public ChatClient openAiChatclient(OpenAiChatModel chatModel){
//        return ChatClient.builder(chatModel).build();
//    }

    @Bean
    public ChatClient ollamaChatclient(OllamaChatModel chatModel){
        return ChatClient.builder(chatModel).build();
    }
}
