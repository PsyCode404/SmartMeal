package com.smartmeal.service;

import com.smartmeal.dto.SmartSuggestionResponseDTO;
import com.smartmeal.entity.Ingredient;
import com.smartmeal.repository.IngredientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {
    private final IngredientRepository ingredientRepository;
    private final RestTemplate restTemplate;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.model:gemini-2.5-flash}")
    private String model;

    public SmartSuggestionResponseDTO getSuggestions(List<String> ingredientIds) {
        try {
            // Fetch ingredient names from database
            List<Ingredient> ingredients = ingredientIds.stream()
                    .map(id -> ingredientRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Ingredient not found with id: " + id)))
                    .collect(Collectors.toList());

            String ingredientNames = ingredients.stream()
                    .map(Ingredient::getName)
                    .collect(Collectors.joining(", "));

            // Create prompt for Gemini API
            String prompt = String.format(
                    "Based on these ingredients: %s, suggest 3-5 delicious recipes that can be made with at least one of these ingredients. " +
                    "For each recipe, provide the name, main ingredients needed, and brief cooking instructions. " +
                    "Format the response clearly with recipe names as headers.",
                    ingredientNames
            );

            // Call Gemini API via REST
            String suggestion = callGeminiAPI(prompt);

            return new SmartSuggestionResponseDTO(suggestion, model);
        } catch (Exception e) {
            log.error("Error in getSuggestions: {}", e.getMessage());
            throw new RuntimeException("Failed to get suggestions: " + e.getMessage());
        }
    }

    private String callGeminiAPI(String prompt) {
        try {
            String url = "https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent?key=" + apiKey;

            String requestBody = String.format(
                    "{\"contents\": [{\"parts\": [{\"text\": \"%s\"}]}]}",
                    escapeJson(prompt)
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> request = new HttpEntity<>(requestBody, headers);
            String response = restTemplate.postForObject(url, request, String.class);

            // Parse response
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);
            JsonNode candidates = root.path("candidates");

            if (candidates.isArray() && candidates.size() > 0) {
                JsonNode content = candidates.get(0).path("content").path("parts");
                if (content.isArray() && content.size() > 0) {
                    return content.get(0).path("text").asText();
                }
            }

            return "No suggestions available";
        } catch (Exception e) {
            log.error("Error calling Gemini API: {}", e.getMessage());
            throw new RuntimeException("Failed to call Gemini API: " + e.getMessage());
        }
    }

    private String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
