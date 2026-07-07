CREATE DATABASE  reminders;
-- ============================================
-- REMINDERS TABLE
-- Created by: Medie Rubuz
-- Team: DiaCore-Meds-track
-- ============================================

CREATE TABLE  reminders (
                            id BIGSERIAL PRIMARY KEY,
                            user_id BIGINT NOT NULL,
                            reminder_time TIMESTAMP NOT NULL,
                            message TEXT NOT NULL,
                            status VARCHAR(20) DEFAULT 'PENDING',
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_reminder_user FOREIGN KEY (user_id) REFERENCES profiles(id) ON DELETE CASCADE
);

-- Create indexes for performance
CREATE INDEX IF NOT EXISTS idx_reminders_user_id ON reminders(user_id);
CREATE INDEX IF NOT EXISTS idx_reminders_status ON reminders(status);
CREATE INDEX IF NOT EXISTS idx_reminders_reminder_time ON reminders(reminder_time);
