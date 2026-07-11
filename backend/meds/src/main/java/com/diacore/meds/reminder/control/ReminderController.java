package com.diacore.meds.reminder.control;

import com.diacore.meds.entity.Reminder;
import com.diacore.meds.reminder.service.ReminderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@RequiredArgsConstructor
public class ReminderController {

    private final ReminderService reminderService;

    /**
     * POST /api/reminders - Create a new reminder
     */
    @PostMapping
    public ResponseEntity<?> createReminder(@RequestBody Reminder reminder) {
        try {
            Reminder created = reminderService.createReminder(reminder);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * GET /api/reminders/user/{userId} - Get all reminders for a user
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getRemindersByUser(@PathVariable Long userId) {
        try {
            List<Reminder> reminders = reminderService.getRemindersByUser(userId);
            return ResponseEntity.ok(reminders);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * GET /api/reminders/user/{userId}/pending - Get pending reminders for a user
     */
    @GetMapping("/user/{userId}/pending")
    public ResponseEntity<?> getPendingRemindersByUser(@PathVariable Long userId) {
        try {
            List<Reminder> reminders = reminderService.getPendingRemindersByUser(userId);
            return ResponseEntity.ok(reminders);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * GET /api/reminders/{id} - Get a single reminder by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getReminderById(@PathVariable Long id) {
        try {
            Reminder reminder = reminderService.getReminderById(id);
            return ResponseEntity.ok(reminder);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * PATCH /api/reminders/{id}/complete - Mark reminder as complete
     * This matches the team requirement: PATCH /api/reminders/{id}
     */
    @PatchMapping("/{id}/complete")
    public ResponseEntity<?> markReminderComplete(@PathVariable Long id) {
        try {
            Reminder updated = reminderService.markReminderComplete(id);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * PATCH /api/reminders/{id}?status=COMPLETED - Update reminder status
     */
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateReminderStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            Reminder updated = reminderService.updateReminderStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * DELETE /api/reminders/{id} - Delete a reminder
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReminder(@PathVariable Long id) {
        try {
            reminderService.deleteReminder(id);
            return ResponseEntity.ok("Reminder deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * GET /api/reminders/user/{userId}/count - Get reminder count for a user
     */
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<?> getReminderCount(@PathVariable Long userId) {
        try {
            long count = reminderService.countRemindersByUser(userId);
            return ResponseEntity.ok("Total reminders: " + count);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }
}