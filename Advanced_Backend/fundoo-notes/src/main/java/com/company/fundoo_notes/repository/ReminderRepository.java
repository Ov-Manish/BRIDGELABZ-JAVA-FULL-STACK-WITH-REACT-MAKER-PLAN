package com.company.fundoo_notes.repository;

import com.company.fundoo_notes.entity.Reminder;
import com.company.fundoo_notes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    List<Reminder> findByUser(User user);

    // Find all untriggered reminders whose time has passed
    // Used by @Scheduled reminder checker
    List<Reminder> findByTriggeredFalseAndReminderTimeBefore(LocalDateTime now);
}