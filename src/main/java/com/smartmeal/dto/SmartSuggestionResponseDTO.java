package com.smartmeal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SmartSuggestionResponseDTO {
    private String suggestion;
    private String model;
}
