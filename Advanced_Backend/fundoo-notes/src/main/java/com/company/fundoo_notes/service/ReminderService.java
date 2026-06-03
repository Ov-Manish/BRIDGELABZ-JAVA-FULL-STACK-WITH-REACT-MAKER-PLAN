package com.company.fundoo_notes.service;

import com.company.fundoo_notes.dto.reminder.ReminderRequestDTO;
import com.company.fundoo_notes.dto.reminder.ReminderResponseDTO;

import java.util.List;

public interface ReminderService {
    ReminderResponseDTO createReminder(ReminderRequestDTO requestDTO);
    List<ReminderResponseDTO> getAllReminders();
    void deleteReminder(Long id);
    void checkAndTriggerReminders(); // called by scheduler
}