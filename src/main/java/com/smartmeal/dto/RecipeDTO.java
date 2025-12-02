package com.smartmeal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeDTO {
    private String id;

    @NotBlank(message = "Recipe name cannot be blank")
    private String name;

    private String instructions;

    @NotBlank(message = "Category ID cannot be blank")
    private String categoryId;

    @NotEmpty(message = "Ingredients list cannot be empty")
    private List<String> ingredientIds;
}
