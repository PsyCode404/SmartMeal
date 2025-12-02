package com.smartmeal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeResponseDTO {
    private String id;
    private String name;
    private String instructions;
    private CategoryDTO category;
    private List<IngredientDTO> ingredients;
}
