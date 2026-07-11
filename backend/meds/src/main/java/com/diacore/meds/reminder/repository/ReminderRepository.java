package com.diacore.meds.reminder.repository;

import com.diacore.meds.reminder.entity.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    // Find all reminders for a specific user
    List<Reminder> findByUserId(Long userId);

    // Find reminders by user and status
    List<Reminder> findByUserIdAndStatus(Long userId, String status);

    // Find pending reminders that are due
    List<Reminder> findByReminderTimeBeforeAndStatus(LocalDateTime time, String status);

    // Count reminders for a user
    long countByUserId(Long userId);

    // Find reminders ordered by time (earliest first)
    @Query("SELECT r FROM Reminder r WHERE r.userId = :userId ORDER BY r.reminderTime ASC")
    List<Reminder> findRemindersByUserOrderedByTime(@Param("userId") Long userId);

    // Find upcoming reminders (next hour)
    @Query("SELECT r FROM Reminder r WHERE r.userId = :userId " +
            "AND r.reminderTime BETWEEN :start AND :end " +
            "AND r.status = 'PENDING'")
    List<Reminder> findUpcomingReminders(@Param("userId") Long userId,
                                         @Param("start") LocalDateTime start,
                                         @Param("end") LocalDateTime end);

    // Delete all reminders for a user
    void deleteByUserId(Long userId);
}