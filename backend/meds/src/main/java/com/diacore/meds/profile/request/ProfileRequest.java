package com.diacore.meds.profile.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProfileRequest {
    private LocalDate diagnosisDate;
    private String firebaseUid;
    private String fullname;
    private String condition;
    private String email;
}

