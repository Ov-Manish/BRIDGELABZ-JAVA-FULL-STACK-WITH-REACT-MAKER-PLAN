package com.company.fundoo_notes.controller;


import com.company.fundoo_notes.constants.AppConstants;
import com.company.fundoo_notes.dto.ApiResponseDTO;
import com.company.fundoo_notes.dto.reminder.ReminderRequestDTO;
import com.company.fundoo_notes.dto.reminder.ReminderResponseDTO;
import com.company.fundoo_notes.service.ReminderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.REMINDERS_BASE)
@RequiredArgsConstructor
public class ReminderController {

    private final ReminderService reminderService;

    @PostMapping
    public ResponseEntity<ApiResponseDTO<ReminderResponseDTO>> createReminder(
            @Valid @RequestBody ReminderRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(AppConstants.REMINDER_CREATED,
                        reminderService.createReminder(requestDTO)));
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<ReminderResponseDTO>>> getAllReminders() {
        return ResponseEntity.ok(ApiResponseDTO.success(
                AppConstants.NOTE_FETCHED, reminderService.getAllReminders()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Void>> deleteReminder(
            @PathVariable Long id) {
        reminderService.deleteReminder(id);
        return ResponseEntity.ok(
                ApiResponseDTO.success(AppConstants.NOTE_DELETED));
    }
}