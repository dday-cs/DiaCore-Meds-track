package com.diacore.meds.profile.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProfileRequest {
    private LocalDate diagnosisDate;
    private String id;
    private String fullname;
    private String condition;
    private String email;
}

