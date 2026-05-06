package com.ai.Spring_ai.Controller;

import com.ai.Spring_ai.entity.Response;
import com.ai.Spring_ai.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<Response> chat(@RequestParam("message") String message) {
       // String response = ollamaChatClient.prompt(message).call().content();
        return ResponseEntity.ok(chatService.sendMessage(message));
    }

    @GetMapping("/prompt")
    public ResponseEntity<String> query(@RequestParam("message") String message) {
        // String response = ollamaChatClient.prompt(message).call().content();
        return ResponseEntity.ok(chatService.prompt(message));
    }

    @GetMapping("/promptflunent")
    public ResponseEntity<String> queryfluent() {
        // String response = ollamaChatClient.prompt(message).call().content();
        return ResponseEntity.ok(chatService.promptFluent());
    }


}
