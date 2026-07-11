package com.diacore.meds.profile.control;
import com.diacore.meds.profile.Service.ProfileService;
import com.diacore.meds.profile.entity.Profile;
import com.diacore.meds.profile.request.ProfileRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {
    //was showing error because i needed a getter and setter so i created profilerequest
    //i know you didn't ask for it
    //you didn't give much information on what those class where suppose to do so i asked claud
    private final ProfileService profileService;

    @Autowired
    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }


    @PostMapping
    public ResponseEntity<?> createProfile(@RequestBody ProfileRequest request) {
        try {
            Profile created = profileService.createProfile(
                    request.getFirebaseUid(),
                    request.getFullname(),
                    request.getCondition(),
                    request.getDiagnosisDate(),
                    request.getEmail()

            );
            return ResponseEntity.status(HttpStatus.CREATED).body(created);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

