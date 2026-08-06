package com.lifeinvader.lifeinvader.service;

import java.util.List;
import java.util.Optional;

import com.lifeinvader.lifeinvader.model.Profile;

public interface ProfileService {
    /**
     * Get all profiles in the database
     * 
     * @return A list of all profiles in the database
     */
    List<Profile> getAllProfiles();

    /**
     * Get a profile by its id
     * 
     * @param id The id of the profile to get
     * @return The profile with the given id
     */
    Optional<Profile> getProfileById(Long id);

    /**
     * Save a profile to the database
     *
     * @param profile The profile to save
     * @return The saved band
     */
    Profile saveProfile(Profile profile);

    /**
     * Update a profile in the database
     *
     * @param id          The id of the band to update
     * @param updatedProfile The updated profile
     * @return The updated profile
     */
    Profile updateProfile(Long id, Profile updateProfile);

    /**
     * Delete a profile from the database
     *
     * @param id The id of the profile to delete
     */
    void deleteProfile(Long id);    
}
