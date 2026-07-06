package com.example.notification_service.repository;

import com.example.notification_service.model.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    List<Reminder> findByUserEmailAndIsFiredFalse(String userEmail);

    // Finds all active reminders that match or have passed the current system time
    List<Reminder> findByReminderTimeBeforeAndIsFiredFalse(LocalDateTime now);
}