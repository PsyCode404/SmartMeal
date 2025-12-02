package com.smartmeal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IngredientDTO {
    private String id;

    @NotBlank(message = "Ingredient name cannot be blank")
    private String name;
}
