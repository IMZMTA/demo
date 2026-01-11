package com.ai.app.controller;

import com.ai.app.dto.Facts;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    @GetMapping("/gem")
    public ResponseEntity<String> gem() {

        return ResponseEntity.status(HttpStatus.OK).body("I am Abdaan");
    }

    @GetMapping("/generate")
    public ResponseEntity<String> generate(@RequestParam String userPrompt) {
        String response = chatClient.prompt()
                .user(userPrompt)
                .call()
                .content();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/generateStream")
    public ResponseEntity<Flux<String>> generateStream(@RequestParam String userPrompt) {
        Flux<String> response = chatClient.prompt()
                .user(userPrompt)
                .stream()
                .content();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/generateChatResponse")
    public ResponseEntity<ChatResponse> generateChatResponse(@RequestParam String userPrompt) {
        ChatResponse response = chatClient.prompt()
                .user(userPrompt)
                .call()
                .chatResponse();



        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/generateJson")
    public ResponseEntity<Facts> generateJson(@RequestParam String userPrompt) {
        Facts response = chatClient.prompt()
                .user(userPrompt)
                .call()
                .entity(Facts.class);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/generateStuffData")
    public ResponseEntity<String> generateStuffData(@RequestParam String userPrompt) {

        String sysPrompt = """
                Give me info about the pain back above kidney.Info should be in mot more than 200 words(Most Important).
                Specific details and option should be mentioned.
                """;

        String response = chatClient.prompt()
                .user(userPrompt)
                .system(sysPrompt)
                .call()
                .content();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/generateExplain")
    public ResponseEntity<String> generateExplain(@RequestParam String userPrompt) {

        String sysPrompt = """
                Give me info about the pain back above kidney.Info should be in mot more than 200 words(Most Important).
                Specific details and option should be mentioned.
                """;

        String response = chatClient.prompt()
                .system(sysPrompt)
                .user(u -> {
                    u.text("Explain me about {topic} in points(10 to be specific)");
                    u.param("topic", userPrompt);
                })
                .call()
                .content();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
