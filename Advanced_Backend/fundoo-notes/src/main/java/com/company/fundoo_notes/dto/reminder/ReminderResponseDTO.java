package com.company.fundoo_notes.dto.reminder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReminderResponseDTO {

    private Long id;
    private Long noteId;
    private String noteTitle;
    private LocalDateTime reminderTime;
    private String message;
    private boolean triggered;
}
