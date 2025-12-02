package com.smartmeal.service;

import com.smartmeal.dto.RecipeDTO;
import com.smartmeal.dto.RecipeResponseDTO;
import com.smartmeal.dto.CategoryDTO;
import com.smartmeal.dto.IngredientDTO;
import com.smartmeal.entity.Recipe;
import com.smartmeal.entity.Category;
import com.smartmeal.entity.Ingredient;
import com.smartmeal.repository.RecipeRepository;
import com.smartmeal.repository.CategoryRepository;
import com.smartmeal.repository.IngredientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeService {
    private final RecipeRepository recipeRepository;
    private final CategoryRepository categoryRepository;
    private final IngredientRepository ingredientRepository;

    public List<RecipeResponseDTO> getAllRecipes() {
        return recipeRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public RecipeResponseDTO getRecipeById(String id) {
        return recipeRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
    }

    public RecipeResponseDTO createRecipe(RecipeDTO recipeDTO) {
        Category category = categoryRepository.findById(recipeDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + recipeDTO.getCategoryId()));

        List<Ingredient> ingredients = recipeDTO.getIngredientIds()
                .stream()
                .map(id -> ingredientRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Ingredient not found with id: " + id)))
                .collect(Collectors.toList());

        Recipe recipe = new Recipe();
        recipe.setName(recipeDTO.getName());
        recipe.setInstructions(recipeDTO.getInstructions());
        recipe.setCategory(category);
        recipe.setIngredients(ingredients);

        Recipe savedRecipe = recipeRepository.save(recipe);
        return toResponseDTO(savedRecipe);
    }

    public RecipeResponseDTO updateRecipe(String id, RecipeDTO recipeDTO) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));

        Category category = categoryRepository.findById(recipeDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + recipeDTO.getCategoryId()));

        List<Ingredient> ingredients = recipeDTO.getIngredientIds()
                .stream()
                .map(ingredientId -> ingredientRepository.findById(ingredientId)
                        .orElseThrow(() -> new RuntimeException("Ingredient not found with id: " + ingredientId)))
                .collect(Collectors.toList());

        recipe.setName(recipeDTO.getName());
        recipe.setInstructions(recipeDTO.getInstructions());
        recipe.setCategory(category);
        recipe.setIngredients(ingredients);

        Recipe updatedRecipe = recipeRepository.save(recipe);
        return toResponseDTO(updatedRecipe);
    }

    public void deleteRecipe(String id) {
        if (!recipeRepository.existsById(id)) {
            throw new RuntimeException("Recipe not found with id: " + id);
        }
        recipeRepository.deleteById(id);
    }

    private RecipeResponseDTO toResponseDTO(Recipe recipe) {
        CategoryDTO categoryDTO = new CategoryDTO(recipe.getCategory().getId(), recipe.getCategory().getName());
        List<IngredientDTO> ingredientDTOs = recipe.getIngredients()
                .stream()
                .map(ing -> new IngredientDTO(ing.getId(), ing.getName()))
                .collect(Collectors.toList());

        return new RecipeResponseDTO(
                recipe.getId(),
                recipe.getName(),
                recipe.getInstructions(),
                categoryDTO,
                ingredientDTOs
        );
    }
}
