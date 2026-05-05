package com.ai.Spring_ai.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

 //   private final ChatClient openAiChatClient;
    private final ChatClient ollamaChatClient;

    public ChatController(ChatClient ollamaChatClient) {
     //   this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam("message") String message) {
        String response = ollamaChatClient.prompt(message).call().content();
        return ResponseEntity.ok(response);
    }
}
