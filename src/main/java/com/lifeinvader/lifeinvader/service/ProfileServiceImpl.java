package com.lifeinvader.lifeinvader.service;

import com.lifeinvader.lifeinvader.repository.ProfileRepository;
import com.lifeinvader.lifeinvader.service.ProfileService;

import java.util.List;
import java.util.Optional;

import com.lifeinvader.lifeinvader.model.Profile;

import org.springframework.stereotype.Service;

@Service
public class ProfileServiceImpl implements ProfileService {
    private final ProfileRepository profileRepository;

    /**
     * {@inheritDoc}
     */
    public ProfileServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Profile> getProfileById(Long id) {
        return profileRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Profile saveProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Profile updateProfile(Long id, Profile updatedProfile) {
        Optional<Profile> profileOptional = profileRepository.findById(id);
        if (profileOptional.isPresent()) {
            Profile profile = profileOptional.get();
            profile.setMemberId(updatedProfile.getMemberId());
            profile.setName(updatedProfile.getName());
            profile.setEmail(updatedProfile.getEmail());
            profile.setStalkers(updatedProfile.getStalkers());
            profile.setStalking(updatedProfile.getStalking());
            profile.setPassword(updatedProfile.getPassword());
            profile.setFriends(updatedProfile.getFriends());
            profile.setOccupation(updatedProfile.getOccupation());
            profile.setProfileImage(updatedProfile.getProfileImage());
            return profileRepository.save(profile);
        } else {
            throw new RuntimeException("Profile not found");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteProfile(Long id) {
        profileRepository.deleteById(id);
    }
}
