package com.company.fundoo_notes.dto.reminder;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReminderRequestDTO {

    @NotNull(message = "Note ID is required")
    private Long noteId;

    @NotNull(message = "Reminder time is required")
    @Future(message = "Reminder time must be in the future")
    private LocalDateTime reminderTime;

    private String message;
}