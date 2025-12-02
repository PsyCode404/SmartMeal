package com.smartmeal.controller;

import com.smartmeal.dto.RecipeDTO;
import com.smartmeal.dto.RecipeResponseDTO;
import com.smartmeal.dto.SmartSuggestionResponseDTO;
import com.smartmeal.service.RecipeService;
import com.smartmeal.service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recipes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RecipeController {
    private final RecipeService recipeService;
    private final GeminiService geminiService;

    @GetMapping
    public ResponseEntity<List<RecipeResponseDTO>> getAllRecipes() {
        return ResponseEntity.ok(recipeService.getAllRecipes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecipeResponseDTO> getRecipeById(@PathVariable String id) {
        return ResponseEntity.ok(recipeService.getRecipeById(id));
    }

    @PostMapping
    public ResponseEntity<RecipeResponseDTO> createRecipe(@Valid @RequestBody RecipeDTO recipeDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recipeService.createRecipe(recipeDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecipeResponseDTO> updateRecipe(@PathVariable String id, @Valid @RequestBody RecipeDTO recipeDTO) {
        return ResponseEntity.ok(recipeService.updateRecipe(id, recipeDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable String id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/smart-suggestion")
    public ResponseEntity<SmartSuggestionResponseDTO> getSmartSuggestion(
            @RequestParam(value = "ingredients", required = false) String ingredientIds) {
        
        List<String> ids;
        if (ingredientIds != null && !ingredientIds.isEmpty()) {
            ids = Arrays.stream(ingredientIds.split(","))
                    .map(String::trim)
                    .collect(Collectors.toList());
        } else {
            ids = List.of();
        }

        SmartSuggestionResponseDTO suggestion = geminiService.getSuggestions(ids);
        return ResponseEntity.ok(suggestion);
    }
}
