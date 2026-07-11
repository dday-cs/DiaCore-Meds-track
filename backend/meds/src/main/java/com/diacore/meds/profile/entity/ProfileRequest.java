package com.diacore.meds.profile.entity;

import java.time.LocalDate;

public class ProfileRequest {
    private LocalDate diagnosisDate;
    private String id;
    private String fullname;
    private String condition;
    private String email;


    public ProfileRequest() {}

    // Getters and setters (required for the profile controller class
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public LocalDate getDiagnosisDate() { return (LocalDate) diagnosisDate; }
    public void setDiagnosisDate(LocalDate diagnosisDate) { this.diagnosisDate =  diagnosisDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email =  email; }

//kkkkk
}

