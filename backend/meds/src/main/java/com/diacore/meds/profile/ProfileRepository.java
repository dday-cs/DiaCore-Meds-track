package com.diacore.meds.profile;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
public class ProfileRepository {

    // i like interface
//interface are easy
    @Repository
    public interface ProfileRepository extends JpaRepository<Profile, String> {
        List<com.diacore.meds.profile.ProfileService> findByfullName(String name);

        List<com.diacore.meds.profile.ProfileService> findByCondition(String condition);

        List<com.diacore.meds.profile.ProfileService> findByNameAndCondition(String name, String condition);

        List<com.diacore.meds.profile.ProfileService> findByemail(String email);

    }

}
