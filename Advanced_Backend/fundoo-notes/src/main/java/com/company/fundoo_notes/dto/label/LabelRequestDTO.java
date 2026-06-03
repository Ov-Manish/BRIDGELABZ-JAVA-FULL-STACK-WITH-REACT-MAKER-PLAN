package com.company.fundoo_notes.dto.label;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LabelRequestDTO {

    @NotBlank(message = "Label name is required")
    private String name;

    private String color;
}