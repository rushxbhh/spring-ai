package com.ai.Spring_ai.service;


import com.ai.Spring_ai.entity.Response;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ChatService {

    private final ChatClient chatClient;
 //   private final Response response;
    @Value("classpath:/prompts/user.st")
    private Resource user;


    @Value("classpath:/prompts/system.st")
    private Resource system;

    public ChatService(ChatClient chatClient){
        this.chatClient = chatClient;

    }

    public Response sendMessage(String message) {
        Prompt prompt = new Prompt(message);
        String prompTemp = "as an expert in progamming and coding write programs in java";
        Response response = chatClient
                .prompt(prompt)
                .user(u -> u.text(prompTemp).param("message", message))
                .call()
                .entity(Response.class);

        return response;
    }

    public String prompt(String message) {

        var systemPromptTemplate = SystemPromptTemplate.builder()
                .template("You are a helpful coding assistant...")
                .build();
        var systemMessage = systemPromptTemplate.createMessage();
        var userPromptTemplate = PromptTemplate.builder()
                .template("What is {techName}? tell me also about {techExample}")
                .build();

        var userMessage = userPromptTemplate.createMessage(Map.of(
                "techName", "Spring",
                "techExample", "spring exception"
        ));

        Prompt prompt = new Prompt(systemMessage, userMessage);
        return this.chatClient.prompt(prompt).call().content();
    }

    public String promptFluent(){

         return this.chatClient
                 .prompt()
                 .system(this.system)
                 .user(user -> user.text(this.user).param("concepts", "advisor in spring ai"))
                 .call()
                 .content();

    }
}
