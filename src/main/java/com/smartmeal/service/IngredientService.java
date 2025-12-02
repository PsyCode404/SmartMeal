package com.smartmeal.service;

import com.smartmeal.dto.IngredientDTO;
import com.smartmeal.entity.Ingredient;
import com.smartmeal.repository.IngredientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IngredientService {
    private final IngredientRepository ingredientRepository;

    public List<IngredientDTO> getAllIngredients() {
        return ingredientRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public IngredientDTO getIngredientById(String id) {
        return ingredientRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Ingredient not found with id: " + id));
    }

    public IngredientDTO createIngredient(IngredientDTO ingredientDTO) {
        Ingredient ingredient = new Ingredient();
        ingredient.setName(ingredientDTO.getName());
        Ingredient savedIngredient = ingredientRepository.save(ingredient);
        return toDTO(savedIngredient);
    }

    public IngredientDTO updateIngredient(String id, IngredientDTO ingredientDTO) {
        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found with id: " + id));
        ingredient.setName(ingredientDTO.getName());
        Ingredient updatedIngredient = ingredientRepository.save(ingredient);
        return toDTO(updatedIngredient);
    }

    public void deleteIngredient(String id) {
        if (!ingredientRepository.existsById(id)) {
            throw new RuntimeException("Ingredient not found with id: " + id);
        }
        ingredientRepository.deleteById(id);
    }

    private IngredientDTO toDTO(Ingredient ingredient) {
        return new IngredientDTO(ingredient.getId(), ingredient.getName());
    }
}
