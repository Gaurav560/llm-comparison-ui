package com.aditi.SpringAI;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/OllamaController")
@CrossOrigin("*")
public class OllamaController {

    private ChatClient chatClient;

    public OllamaController(OllamaChatModel chatModel){
        this.chatClient= ChatClient.create(chatModel);
    }
    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String  message){

        //by using chatClient so the advantage is that we can use meta data we have many methods that we can use
        String response=chatClient
                .prompt(message)
                .call()
                .content();
        return ResponseEntity.ok(response);
    }
}


//in ollama there are many models, so we can also use mystrail is by default