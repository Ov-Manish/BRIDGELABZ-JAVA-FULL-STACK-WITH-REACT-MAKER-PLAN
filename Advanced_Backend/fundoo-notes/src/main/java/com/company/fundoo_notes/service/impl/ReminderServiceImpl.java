package com.company.fundoo_notes.service.impl;

import com.company.fundoo_notes.dto.reminder.ReminderRequestDTO;
import com.company.fundoo_notes.dto.reminder.ReminderResponseDTO;
import com.company.fundoo_notes.entity.Note;
import com.company.fundoo_notes.entity.Reminder;
import com.company.fundoo_notes.entity.User;
import com.company.fundoo_notes.exception.NoteNotFoundException;
import com.company.fundoo_notes.repository.NoteRepository;
import com.company.fundoo_notes.repository.ReminderRepository;
import com.company.fundoo_notes.service.ReminderService;
import com.company.fundoo_notes.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReminderServiceImpl implements ReminderService {

    private final ReminderRepository reminderRepository;
    private final NoteRepository noteRepository;
    private final SecurityUtils securityUtils;

    @Override
    @Transactional
    public ReminderResponseDTO createReminder(ReminderRequestDTO requestDTO) {
        User currentUser = securityUtils.getCurrentUser();

        Note note = noteRepository.findByIdAndUser(
                        requestDTO.getNoteId(), currentUser)
                .orElseThrow(() ->
                        new NoteNotFoundException(requestDTO.getNoteId()));

        Reminder reminder = Reminder.builder()
                .reminderTime(requestDTO.getReminderTime())
                .message(requestDTO.getMessage())
                .note(note)
                .user(currentUser)
                .build();

        return mapToDTO(reminderRepository.save(reminder));
    }

    @Override
    public List<ReminderResponseDTO> getAllReminders() {
        User currentUser = securityUtils.getCurrentUser();
        return reminderRepository.findByUser(currentUser)
                .stream().map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteReminder(Long id) {
        reminderRepository.deleteById(id);
    }

    // @Scheduled runs this method automatically every 60 seconds
    // Checks for due reminders and sends emails via RabbitMQ
    @Scheduled(fixedRate = 3600)
    @Override
    @Transactional
    public void checkAndTriggerReminders() {
        List<Reminder> dueReminders = reminderRepository
                .findByTriggeredFalseAndReminderTimeBefore(LocalDateTime.now());

        dueReminders.forEach(reminder -> {
            System.out.println(
                    "Reminder for: " + reminder.getUser().getEmail()
                            + " | Note: " + reminder.getNote().getTitle());

            reminder.setTriggered(true);
            reminderRepository.save(reminder);

            System.out.println("Reminder triggered for: "
                    + reminder.getUser().getEmail());
        });
    }

    private ReminderResponseDTO mapToDTO(Reminder reminder) {
        return ReminderResponseDTO.builder()
                .id(reminder.getId())
                .noteId(reminder.getNote().getId())
                .noteTitle(reminder.getNote().getTitle())
                .reminderTime(reminder.getReminderTime())
                .message(reminder.getMessage())
                .triggered(reminder.isTriggered())
                .build();
    }
}