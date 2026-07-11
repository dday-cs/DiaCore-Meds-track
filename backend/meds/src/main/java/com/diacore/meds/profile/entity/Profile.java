package com.diacore.meds.profile.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "dia_user")
@Data
public class Profile {

    @Id
    @Column(name = "firebase_uid", length = 50, nullable = false, unique = true)
    private String firebaseUid;

    @Column(name = "email", length = 255, unique = true, nullable = false)
    private String email;

    @Column(name = "full_name", length = 100)
    private String fullName;

    @Column(name = "condition_type", length = 30)
    private String conditionType;

    @Column(name = "diagnosis_date")
    private LocalDate diagnosisDate;

    @Column(name = "preferred_units", length = 20)
    private String preferredUnits;

    @Column(name = "timezone", length = 50)
    private String timezone;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}