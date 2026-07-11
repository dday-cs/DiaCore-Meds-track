package com.diacore.meds.profile.Service;

import com.diacore.meds.profile.entity.Profile;
import com.diacore.meds.profile.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ProfileService {

    // might have to remove to verification for the condition type i didn't know the exact data type
    private final ProfileRepository profileRepository;

    @Autowired
    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    // entityuser to Profile
    public Profile createProfile(String id, String name, String condition, LocalDate diagnosisDate, String email) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID must not be empty.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty.");
        }

        if (condition == null || (!condition.equals("type 1") && !condition.equals("Type 2"))) {
            throw new IllegalArgumentException("Condition must be 1 or 2, but was: " + condition);
        }

        Profile profile = new Profile(id, name, condition, diagnosisDate,email );
        return profileRepository.save(profile);

    }
}



