package com.example.notification_service.controller;

import com.example.notification_service.client.NoteClient;
import com.example.notification_service.dto.NoteDTO;
import com.example.notification_service.exception.ResourceNotFoundException;
import com.example.notification_service.model.Reminder;
import com.example.notification_service.repository.ReminderRepository;
import com.example.notification_service.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reminders")
public class ReminderController {

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private NoteClient noteClient;

    @Autowired
    private EmailService emailService;

    @PostMapping("/create")
    public ResponseEntity<?> createReminder(
            @RequestBody Reminder reminder,
            @RequestHeader("Authorization") String token) {

        // 1. Fetch the note from NOTES-SERVICE using Feign Client
        ResponseEntity<NoteDTO> noteResponse = noteClient.getNoteById(reminder.getNoteId(), token);

        if (noteResponse.getBody() == null) {
            throw new ResourceNotFoundException("Validation Failed: Note does not exist or access denied.");
        }

        NoteDTO note = noteResponse.getBody();

        // 2. Set details and save the reminder
        reminder.setNoteTitle(note.getTitle());
        reminder.setFired(false);
        Reminder savedReminder = reminderRepository.save(reminder);

        // 3. Send email asynchronously to confirm reminder assignment
        String emailSubject = "Reminder Scheduled: " + note.getTitle();
        String emailBody = "<h3>Hello!</h3>"
                + "<p>You have scheduled a reminder for your note: <strong>" + note.getTitle() + "</strong></p>"
                + "<p><strong>Scheduled Time:</strong> " + reminder.getReminderTime() + "</p>"
                + "<p><strong>Message:</strong> " + reminder.getMessage() + "</p>"
                + "<br>"
                + "<p>Best regards,<br>Fundoo Notes Team</p>";
        
        emailService.sendHtmlEmailAsync(reminder.getUserEmail(), emailSubject, emailBody);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedReminder);
    }

    @GetMapping("/active")
    public ResponseEntity<List<Reminder>> getActiveReminders(@RequestParam("email") String email) {
        return ResponseEntity.ok(reminderRepository.findByUserEmailAndIsFiredFalse(email));
    }
}