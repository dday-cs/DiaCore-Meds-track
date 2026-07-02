package com.diacore.meds.service;

import com.diacore.meds.entity.Reminder;
import com.diacore.meds.repository.ReminderRepository;
import com.diacore.meds.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReminderService {

    private final ReminderRepository reminderRepository;
    private final ProfileRepository profileRepository;

    /**
     * CREATE: Create a new reminder
     */
    @Transactional
    public Reminder createReminder(Reminder reminder) {
        // Validate that the user exists
        if (!profileRepository.existsById(reminder.getUserId())) {
            throw new RuntimeException("User not found with id: " + reminder.getUserId());
        }

        reminder.setStatus("PENDING");
        return reminderRepository.save(reminder);
    }

    /**
     * UPDATE: Mark reminder as complete
     */
    @Transactional
    public Reminder markReminderComplete(Long id) {
        Reminder reminder = reminderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found with id: " + id));

        reminder.setStatus("COMPLETED");
        return reminderRepository.save(reminder);
    }

    /**
     * READ: Get all reminders for a user
     */
    public List<Reminder> getRemindersByUser(Long userId) {
        if (!profileRepository.existsById(userId)) {
            throw new RuntimeException("User not found with id: " + userId);
        }
        return reminderRepository.findByUserId(userId);
    }

    /**
     * READ: Get pending reminders for a user
     */
    public List<Reminder> getPendingRemindersByUser(Long userId) {
        if (!profileRepository.existsById(userId)) {
            throw new RuntimeException("User not found with id: " + userId);
        }
        return reminderRepository.findByUserIdAndStatus(userId, "PENDING");
    }

    /**
     * READ: Get a single reminder by ID
     */
    public Reminder getReminderById(Long id) {
        return reminderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reminder not found with id: " + id));
    }

    /**
     * UPDATE: Update reminder status (generic)
     */
    @Transactional
    public Reminder updateReminderStatus(Long id, String status) {
        Reminder reminder = getReminderById(id);
        reminder.setStatus(status.toUpperCase());
        return reminderRepository.save(reminder);
    }

    /**
     * DELETE: Delete a reminder
     */
    @Transactional
    public void deleteReminder(Long id) {
        if (!reminderRepository.existsById(id)) {
            throw new RuntimeException("Reminder not found with id: " + id);
        }
        reminderRepository.deleteById(id);
    }

    /**
     * READ: Count reminders for a user
     */
    public long countRemindersByUser(Long userId) {
        return reminderRepository.countByUserId(userId);
    }

    /**
     * BACKGROUND JOB: Auto-mark expired reminders
     */
    @Transactional
    public void autoMarkExpiredReminders() {
        LocalDateTime now = LocalDateTime.now();
        List<Reminder> expiredReminders = reminderRepository
                .findByReminderTimeBeforeAndStatus(now, "PENDING");

        expiredReminders.forEach(reminder -> {
            reminder.setStatus("EXPIRED");
        });
        reminderRepository.saveAll(expiredReminders);
    }
}