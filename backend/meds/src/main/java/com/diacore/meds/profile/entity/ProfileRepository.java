package com.diacore.meds.profile.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, String> {
    List<Profile> findByfullName(String name);

    List<Profile> findByCondition(String condition);

    List<Profile> findByNameAndCondition(String name, String condition);

    List<Profile> findByemail(String email);

}
