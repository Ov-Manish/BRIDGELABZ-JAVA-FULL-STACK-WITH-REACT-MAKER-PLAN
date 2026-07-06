package com.example.notification_service.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminders")
@Data

public class Reminder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long noteId;
    private String noteTitle;
    private String userEmail;
    private String message;
    private LocalDateTime reminderTime;
    private boolean isFired;
}