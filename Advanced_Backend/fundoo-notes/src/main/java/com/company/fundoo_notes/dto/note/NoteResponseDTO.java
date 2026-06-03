package com.company.fundoo_notes.dto.note;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoteResponseDTO {

    private Long id;
    private String title;
    private String content;
    private String state;
    private boolean pinned;
    private String color;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> labelNames;
}