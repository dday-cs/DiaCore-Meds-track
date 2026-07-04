package com.diacore.meds.profile.Profile;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Dia_User")
public class Profile {
    @Id
    @Column(name = "id", length = 30)
    private String id;

    @Column(name = "firebase_uid", length = 50, unique = true, nullable = false)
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

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public Profile() {}

    // Getters and setters
    public String getId()
    {
        return id;
    }
    public void setId(String id)
    {
        this.id = id;
    }

    public String getFirebaseUid()
    {
        return firebaseUid;
    }
    public void setFirebaseUid(String firebaseUid)
    {
        this.firebaseUid = firebaseUid;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getConditionType() { return conditionType; }
    public void setConditionType(String conditionType) { this.conditionType = conditionType; }

    public LocalDate getDiagnosisDate() { return diagnosisDate; }
    public void setDiagnosisDate(LocalDate diagnosisDate) { this.diagnosisDate = diagnosisDate; }

    public String getPreferredUnits() { return preferredUnits; }
    public void setPreferredUnits(String preferredUnits) { this.preferredUnits = preferredUnits; }

    public String getTimezone() { return timezone; }
    public void setTimezone(String timezone) { this.timezone = timezone; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}