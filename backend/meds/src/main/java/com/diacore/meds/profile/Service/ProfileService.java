package com.diacore.meds.profile.Service;

import com.diacore.meds.profile.entity.Profile;
import com.diacore.meds.profile.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;

    @Autowired
    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile createProfile(String firebaseUid, String fullName, String conditionType, LocalDate diagnosisDate, String email) {

        if (firebaseUid == null || firebaseUid.isBlank()) {
            throw new IllegalArgumentException("Firebase UID must not be empty.");
        }

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty.");
        }

        if (conditionType == null || (!conditionType.equalsIgnoreCase("type 1") && !conditionType.equalsIgnoreCase("type 2"))) {
            throw new IllegalArgumentException("Condition must be Type 1 or Type 2, but was: " + conditionType);
        }

        Profile profile = new Profile();
        profile.setFirebaseUid(firebaseUid);
        profile.setFullName(fullName);
        profile.setConditionType(conditionType);
        profile.setDiagnosisDate(diagnosisDate);
        profile.setEmail(email);

        return profileRepository.save(profile);
    }
}