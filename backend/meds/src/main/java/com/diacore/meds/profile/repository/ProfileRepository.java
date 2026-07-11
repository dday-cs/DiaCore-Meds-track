package com.diacore.meds.profile.repository;

import com.diacore.meds.profile.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, String> {

    List<Profile> findByFullName(String fullName);

    List<Profile> findByConditionType(String conditionType);

    List<Profile> findByFullNameAndConditionType(String fullName, String conditionType);

    List<Profile> findByEmail(String email);
}