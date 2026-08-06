package com.lifeinvader.lifeinvader.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifeinvader.lifeinvader.model.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
