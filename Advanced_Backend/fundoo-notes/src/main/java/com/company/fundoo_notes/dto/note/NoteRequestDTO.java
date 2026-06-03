package com.company.fundoo_notes.dto.note;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class NoteRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String content;

    private String color;

    private List<Long> labelIds;
}