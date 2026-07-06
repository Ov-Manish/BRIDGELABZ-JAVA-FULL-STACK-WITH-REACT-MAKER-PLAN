package com.example.notification_service.sheduler;

import com.example.notification_service.model.Reminder;
import com.example.notification_service.repository.ReminderRepository;
import com.example.notification_service.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class NotificationScheduler {

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private EmailService emailService;

    // Runs automatically every 60 seconds (60000 milliseconds)
    @Scheduled(fixedRate = 60000)
    public void processDueReminders() {
        LocalDateTime now = LocalDateTime.now();
        System.out.println("⏰ Checking MySQL database for pending reminders at: " + now);

        List<Reminder> dueReminders = reminderRepository.findByReminderTimeBeforeAndIsFiredFalse(now);

        if (!dueReminders.isEmpty()) {
            for (Reminder reminder : dueReminders) {
                System.out.println("\n🚨🚨 [FUNDOO NOTIFICATION TRIGGERED] 🚨🚨");
                System.out.println("Alert for user: " + reminder.getUserEmail());
                System.out.println("Note Association ID: " + reminder.getNoteId());
                System.out.println("Message: " + reminder.getMessage());
                System.out.println("----------------------------------------------\n");

                // Trigger the reminder email
                String subject = "Reminder Alert: " + (reminder.getNoteTitle() != null ? reminder.getNoteTitle() : "Your Note");
                String body = "<h3>Hello!</h3>"
                        + "<p>This is a reminder alert for your note: <strong>" 
                        + (reminder.getNoteTitle() != null ? reminder.getNoteTitle() : "Untitled Note") + "</strong></p>"
                        + "<p><strong>Message:</strong> " + reminder.getMessage() + "</p>"
                        + "<br>"
                        + "<p>Best regards,<br>Fundoo Notes Team</p>";

                try {
                    emailService.sendHtmlEmailAsync(reminder.getUserEmail(), subject, body);
                } catch (Exception e) {
                    System.err.println("Failed to trigger reminder email: " + e.getMessage());
                }

                reminder.setFired(true);
                reminderRepository.save(reminder);
            }
        }
    }
}