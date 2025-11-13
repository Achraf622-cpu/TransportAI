package org.example.transport.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller for testing AI/LLM directly
 */
@RestController
@RequestMapping("/api/ai")
@Tag(name = "AI Testing", description = "Test AI/LLM with custom prompts")
public class AITestController {

    @Autowired(required = false)
    private ChatModel chatModel;

    @PostMapping("/ask")
    @Operation(summary = "Ask AI a question", description = "Send a custom prompt to the AI and get a response")
    public ResponseEntity<Map<String, Object>> askAI(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        
        if (chatModel == null) {
            response.put("error", "AI/ChatModel is not available. Make sure Ollama is running.");
            response.put("ollamaUrl", "http://localhost:11434");
            response.put("suggestion", "Run: ollama serve");
            return ResponseEntity.status(503).body(response);
        }

        String question = request.get("prompt");
        if (question == null || question.trim().isEmpty()) {
            response.put("error", "Please provide a 'prompt' field in the request body");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            // Call AI model
            Prompt prompt = new Prompt(new UserMessage(question));
            String aiResponse = chatModel.call(prompt).getResult().getOutput().getContent();
            
            response.put("prompt", question);
            response.put("response", aiResponse);
            response.put("model", "tinyllama");
            response.put("status", "success");
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("error", "Failed to get AI response: " + e.getMessage());
            response.put("prompt", question);
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/status")
    @Operation(summary = "Check AI status", description = "Check if AI/Ollama is available")
    public ResponseEntity<Map<String, Object>> getAIStatus() {
        Map<String, Object> status = new HashMap<>();
        
        status.put("aiAvailable", chatModel != null);
        status.put("ollamaUrl", "http://localhost:11434");
        
        if (chatModel != null) {
            status.put("status", "Connected");
            status.put("model", "tinyllama");
            status.put("message", "AI is ready to use");
        } else {
            status.put("status", "Disconnected");
            status.put("message", "Ollama is not running or not configured");
            status.put("suggestion", "Run 'ollama serve' in a terminal");
        }
        
        return ResponseEntity.ok(status);
    }
}
