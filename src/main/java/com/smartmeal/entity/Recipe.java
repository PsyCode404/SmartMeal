package com.smartmeal.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Document(collection = "recipes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {
    @Id
    private String id;

    @NotBlank(message = "Recipe name cannot be blank")
    private String name;

    private String instructions;

    @NotNull(message = "Category cannot be null")
    @DBRef
    private Category category;

    @NotNull(message = "Ingredients list cannot be null")
    @DBRef
    private List<Ingredient> ingredients;
}
